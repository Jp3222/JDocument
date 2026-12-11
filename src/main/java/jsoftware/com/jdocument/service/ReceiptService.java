/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jdocument.service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;
import jsoftware.com.jblue.model.abst.AbstractService;
import jsoftware.com.jblue.sys.SystemSession;
import jsoftware.com.jdocument.model.dao.PaymentViewsDAO;
import jsoftware.com.jdocument.model.dto.CrossedWaterIntakePaymentsDTO;
import jsoftware.com.jdocument.model.dto.wrp.ReceiptWrapperDTO;
import jsoftware.com.jutil.db.JDBConnection;

/**
 *
 * @author juanp
 */
public abstract class ReceiptService extends AbstractService {

    protected static final DateTimeFormatter DATE_TIME_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    protected static final NumberFormat CURRENCY_FMT = NumberFormat.getCurrencyInstance(Locale.of("es", "MX"));

    protected static final Font TITLE_FONT = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 15, Color.BLACK);
    protected static final Font SUBTITLE_FONT = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.DARK_GRAY);
    protected static final Font LABEL_FONT = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.BLACK);
    protected static final Font VALUE_FONT = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
    protected static final Font HEADER_FONT = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, Color.WHITE);
    protected static final Font CELL_FONT = FontFactory.getFont(FontFactory.HELVETICA, 8, Color.BLACK);
    protected static final Font TOTAL_FONT = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.BLACK);
    protected static final Font BODY_FONT = VALUE_FONT;
    PaymentViewsDAO dao;

    public ReceiptService(boolean dev_flag, String process_name) {
        super(dev_flag, process_name);
        this.dao = new PaymentViewsDAO();
    }

    private void payment(JDBConnection connection, ReceiptWrapperDTO wrp) throws SQLException {
        Optional<CrossedWaterIntakePaymentsDTO> optional = dao.getPayment(connection, error_code);
        if (optional.isEmpty()) {
            return;
        }
        CrossedWaterIntakePaymentsDTO payment = optional.get();
    }

    public void header(JDBConnection connection, Document document, ReceiptWrapperDTO wrp) throws SQLException {

    }

    public void detail(JDBConnection connection, ReceiptWrapperDTO wrp) throws SQLException {
    }

    public void export(JDBConnection connection, ReceiptWrapperDTO wrp) throws SQLException {
    }

    public Document getDocumentPdf(FileOutputStream fos) {
        Document document = new Document(PageSize.LETTER, 36, 36, 36, 36);
        PdfWriter.getInstance(document, fos);
        document.open();
        return document;
    }

    protected void addInfoPair(PdfPTable table, String l1, String v1, String l2, String v2) {
        table.addCell(makeMetaCell(l1, LABEL_FONT, new Color(248, 249, 250), Element.ALIGN_LEFT));
        table.addCell(makeMetaCell(safe(v1), VALUE_FONT, Color.WHITE, Element.ALIGN_LEFT));
        table.addCell(makeMetaCell(l2, LABEL_FONT, new Color(248, 249, 250), Element.ALIGN_LEFT));
        table.addCell(makeMetaCell(safe(v2), VALUE_FONT, Color.WHITE, Element.ALIGN_LEFT));
    }

    protected PdfPCell makeMetaCell(String text, Font font, Color bg, int align) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(bg);
        cell.setHorizontalAlignment(align);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(5f);
        return cell;
    }

    protected void addBodyCell(PdfPTable table, String text, int align, Color bg) {
        PdfPCell cell = new PdfPCell(new Phrase(text, CELL_FONT));
        cell.setBackgroundColor(bg);
        cell.setHorizontalAlignment(align);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(5f);
        table.addCell(cell);
    }

    protected String formatDate(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(DATE_TIME_FMT) : "";
    }

    protected String formatCurrency(BigDecimal value) {
        return CURRENCY_FMT.format(value != null ? value : BigDecimal.ZERO);
    }

    protected String safe(String value) {
        return value != null ? value : "";
    }

    public abstract boolean export(JDBConnection connection, SystemSession ss, ReceiptWrapperDTO dto, Path outputPath);
}
