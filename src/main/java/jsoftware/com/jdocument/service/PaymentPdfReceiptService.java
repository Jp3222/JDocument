package jsoftware.com.jdocument.service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import jsoftware.com.jblue.sys.SystemSession;
import jsoftware.com.jdocument.model.dto.CrossedWaterIntakePaymentsDTO;
import jsoftware.com.jdocument.model.dto.PaymentDetailDocDTO;
import jsoftware.com.jdocument.model.dto.PaymentHeaderDocDTO;
import jsoftware.com.jdocument.model.dto.wrp.ReceiptWrapperDTO;
import static jsoftware.com.jdocument.service.ReceiptService.SUBTITLE_FONT;
import static jsoftware.com.jdocument.service.ReceiptService.TITLE_FONT;
import jsoftware.com.jutil.db.JDBConnection;

public class PaymentPdfReceiptService extends ReceiptService {

    public PaymentPdfReceiptService(boolean dev_flag, String process_name) {
        super(dev_flag, process_name);
    }

    @Override
    public boolean export(JDBConnection connection, SystemSession ss, ReceiptWrapperDTO dto, Path outputPath) {
        if (connection == null || dto == null || outputPath == null) {
            return false;
        }

        try (FileOutputStream fos = new FileOutputStream(outputPath.toFile())) {
            Optional<CrossedWaterIntakePaymentsDTO> paymentOptional = dao.getPayment(connection, dto.getFolio());
            if (paymentOptional.isEmpty()) {
                return false;
            }
            CrossedWaterIntakePaymentsDTO payment = paymentOptional.get();
            dto.setPayment(payment);

            PaymentHeaderDocDTO header = dao.getPaymentHeader(connection, dto.getFolio()).orElse(null);
            if (header != null) {
                dto.setHeader(header);
            }

            List<PaymentDetailDocDTO> details = dao.getPaymentDetail(connection, dto.getFolio());
            if (details != null && !details.isEmpty()) {
                dto.setDetail(details);
            }

            Document document = getDocumentPdf(fos);

            // 1. Encabezado institucional y tipo de comprobante
            Paragraph title = new Paragraph(safeText(payment.getCommittee(), "COMITÉ DE AGUA POTABLE"), TITLE_FONT);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            Paragraph subtitle = new Paragraph(safeText(payment.getPaymentType(), "COMPROBANTE DE PAGO"), SUBTITLE_FONT);
            subtitle.setAlignment(Element.ALIGN_CENTER);
            subtitle.setSpacingAfter(6f);
            document.add(subtitle);

            String orgMeta = "Oficina: %s | Administración: %s | Año fiscal: %s"
                    .formatted(
                            safeText(payment.getOffice(), "N/A"),
                            safeText(payment.getAdministration(), "N/A"),
                            safeText(payment.getFiscalYear(), header != null ? safeText(header.getIssuedFiscalYear(), "N/A") : "N/A")
                    );
            Paragraph metaLine = new Paragraph(orgMeta, VALUE_FONT);
            metaLine.setAlignment(Element.ALIGN_CENTER);
            metaLine.setSpacingAfter(12f);
            document.add(metaLine);

            // 2. Datos generales del contribuyente, toma y operación
            PdfPTable infoTable = new PdfPTable(4);
            infoTable.setWidthPercentage(100f);
            infoTable.setWidths(new float[]{22f, 28f, 23f, 27f});
            infoTable.setSpacingAfter(12f);

            addInfoPair(
                    infoTable, "Contribuyente:", safeText(payment.getUserName(), ""),
                    "No. de toma:", safeText(payment.getWaterIntakeNumber(), ""));
            addInfoPair(infoTable, "Identificador toma:", safeText(payment.getRecordId(), ""),
                    "No. de pago / Folio:", safeText(payment.getFolio(), String.valueOf(dto.getFolio())));
            addInfoPair(infoTable, "Fecha emisión:", formatDateSafe(payment.getRegistrationDate()),
                    "Fecha pago:", formatDateSafe(payment.getPaymentDate()));
            addInfoPair(infoTable, "Empleado cobró:", safeText(payment.getRegisteredByEmployee(), ""),
                    "No. operación:", safeText(payment.getOperationNumber(), ""));
            addInfoPair(infoTable, "Método pago:", safeText(payment.getPaymentMethod(), ""),
                    "Estatus:", safeText(payment.getStatus(), ""));

            String bankRef = header != null ? safeText(header.getBankReference(), "") : "";
            String shift = header != null ? safeText(header.getCashierShift(), "") : "";
            addInfoPair(infoTable, "Referencia bancaria:", bankRef,
                    "Turno / Caja:", shift);

            String authorizer = header != null ? safeText(header.getTransactionAuthorizer(), "") : "";
            String uuid = header != null ? safeText(header.getUuid(), "") : "";
            addInfoPair(infoTable, "Autoriza:", authorizer,
                    "UUID / Folio fiscal:", uuid);

            document.add(infoTable);

            // 3. Tabla de conceptos pagados (valores directos de la vista)
            PdfPTable itemsTable = new PdfPTable(8);
            itemsTable.setWidthPercentage(100f);
            itemsTable.setWidths(new float[]{6f, 24f, 11f, 12f, 11.5f, 11.5f, 11.5f, 12.5f});
            itemsTable.setSpacingAfter(10f);

            String[] headers = {
                "No.", "Concepto", "Periodo", "Ejercicio fiscal",
                "Subtotal", "Recargos", "Descuentos", "Total"
            };
            Color headerBg = new Color(25, 65, 115);

            for (String h : headers) {
                PdfPCell hCell = new PdfPCell(new Phrase(h, HEADER_FONT));
                hCell.setBackgroundColor(headerBg);
                hCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                hCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                hCell.setPadding(6f);
                itemsTable.addCell(hCell);
            }

            boolean alternateRow = false;
            Color altBg = new Color(245, 248, 252);

            if (details != null && !details.isEmpty()) {
                for (PaymentDetailDocDTO item : details) {
                    Color rowBg = alternateRow ? altBg : Color.WHITE;
                    alternateRow = !alternateRow;

                    String conceptText = safeText(item.getDescription(), safeText(item.getConcept(), ""));
                    addBodyCell(itemsTable, safeText(item.getSequenceNumber(), "-"), Element.ALIGN_CENTER, rowBg);
                    addBodyCell(itemsTable, conceptText, Element.ALIGN_LEFT, rowBg);
                    addBodyCell(itemsTable, safeText(item.getPeriod(), "-"), Element.ALIGN_CENTER, rowBg);
                    addBodyCell(itemsTable, safeText(item.getPaidFiscalYear(), "-"), Element.ALIGN_CENTER, rowBg);
                    addBodyCell(itemsTable, formatCurrencyText(item.getSubTotal()), Element.ALIGN_RIGHT, rowBg);
                    addBodyCell(itemsTable, formatCurrencyText(item.getSurcharges()), Element.ALIGN_RIGHT, rowBg);
                    addBodyCell(itemsTable, formatCurrencyText(item.getDiscounts()), Element.ALIGN_RIGHT, rowBg);
                    addBodyCell(itemsTable, formatCurrencyText(item.getTotal()), Element.ALIGN_RIGHT, rowBg);
                }
            }

            document.add(itemsTable);

            // 4. Resumen de importes desde cabecera de la vista
            PdfPTable summaryTable = new PdfPTable(2);
            summaryTable.setWidthPercentage(45f);
            summaryTable.setHorizontalAlignment(Element.ALIGN_RIGHT);
            summaryTable.setWidths(new float[]{55f, 45f});

            addSummaryRow(summaryTable, "Subtotal:", formatCurrencyText(header != null ? header.getSubTotal() : null), false);
            addSummaryRow(summaryTable, "Recargos:", formatCurrencyText(header != null ? header.getSurcharges() : null), false);
            addSummaryRow(summaryTable, "Descuentos:", formatCurrencyText(header != null ? header.getDiscounts() : null), false);
            addSummaryRow(summaryTable, "TOTAL A PAGAR:", formatCurrencyText(header != null ? header.getTotal() : null), true);
            addSummaryRow(summaryTable, "Recibido:", formatCurrencyText(header != null ? header.getReceivedAmount() : null), false);
            addSummaryRow(summaryTable, "Cambio:", formatCurrencyText(header != null ? header.getChangeAmount() : null), false);

            document.add(summaryTable);

            // 5. Historial de último pago registrado en la toma
            Paragraph lastPaymentInfo = new Paragraph(
                    "Último pago registrado — Año: %s | Mes: %s | Importe: %s"
                            .formatted(
                                    safeText(payment.getLastPaidYear(), "-"),
                                    safeText(payment.getLastPaidMonth(), "-"),
                                    formatCurrencyText(payment.getLastPaidAmount())
                            ),
                    VALUE_FONT
            );
            lastPaymentInfo.setSpacingBefore(10f);
            document.add(lastPaymentInfo);

            document.close();
            return true;
        } catch (IOException | SQLException ex) {
            System.getLogger(PaymentPdfReceiptService.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    private String safeText(String value, String fallback) {
        return (value == null || value.isBlank()) ? fallback : value.trim();
    }

    private String formatCurrencyText(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return formatCurrency(BigDecimal.ZERO);
        }
        try {
            return formatCurrency(new BigDecimal(rawValue.trim().replace(",", "")));
        } catch (NumberFormatException ex) {
            return rawValue.trim();
        }
    }

    private String formatDateSafe(String rawDate) {
        if (rawDate == null || rawDate.isBlank()) {
            return "";
        }
        String normalized = rawDate.trim().replace(" ", "T");
        try {
            return formatDate(LocalDateTime.parse(normalized));
        } catch (Exception ex) {
            return rawDate.trim();
        }
    }

    private void addSummaryRow(PdfPTable table, String label, String value, boolean highlight) {
        Color bg = highlight ? new Color(230, 236, 245) : Color.WHITE;
        var font = highlight ? TOTAL_FONT : VALUE_FONT;

        PdfPCell lblCell = new PdfPCell(new Phrase(label, font));
        lblCell.setBackgroundColor(bg);
        lblCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        lblCell.setPadding(6f);
        table.addCell(lblCell);

        PdfPCell valCell = new PdfPCell(new Phrase(value, font));
        valCell.setBackgroundColor(bg);
        valCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        valCell.setPadding(6f);
        table.addCell(valCell);
    }
}
