package jsoftware.com.jdocument.service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PaymentExcelReceiptService {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void export() {
    }

    public void generatePaymentFormatXlsx(
            Path outputPath,
            String folio,
            String userName,
            String waterIntakeCode,
            int fiscalYear,
            BigDecimal subtotal,
            BigDecimal discount,
            BigDecimal surcharge,
            BigDecimal totalAmount,
            String observations
    ) throws IOException {

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Formato de Pago");
            sheet.setDisplayGridlines(true);

            // Estilos
            Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 14);
            CellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setFont(titleFont);

            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            setBorders(headerStyle);

            CellStyle labelStyle = workbook.createCellStyle();
            Font boldFont = workbook.createFont();
            boldFont.setBold(true);
            labelStyle.setFont(boldFont);
            setBorders(labelStyle);

            CellStyle textStyle = workbook.createCellStyle();
            setBorders(textStyle);

            CellStyle currencyStyle = workbook.createCellStyle();
            currencyStyle.setDataFormat(workbook.createDataFormat().getFormat("$#,##0.00"));
            setBorders(currencyStyle);

            CellStyle totalCurrencyStyle = workbook.createCellStyle();
            totalCurrencyStyle.setFont(boldFont);
            totalCurrencyStyle.setDataFormat(workbook.createDataFormat().getFormat("$#,##0.00"));
            totalCurrencyStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            totalCurrencyStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            setBorders(totalCurrencyStyle);

            // Título
            int rowIdx = 0;
            Row titleRow = sheet.createRow(rowIdx++);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("COMPROBANTE / FORMATO DE PAGO - JBLUE");
            titleCell.setCellStyle(titleStyle);

            rowIdx++; // Fila vacía

            // Datos generales del pago
            rowIdx = writeKeyValueRow(sheet, rowIdx++, "Folio", folio, labelStyle, textStyle);
            rowIdx = writeKeyValueRow(sheet, rowIdx++, "Fecha de emisión", LocalDateTime.now().format(DATE_FMT), labelStyle, textStyle);
            rowIdx = writeKeyValueRow(sheet, rowIdx++, "Usuario", userName, labelStyle, textStyle);
            rowIdx = writeKeyValueRow(sheet, rowIdx++, "Toma / Contrato", waterIntakeCode, labelStyle, textStyle);
            rowIdx = writeKeyValueRow(sheet, rowIdx++, "Ejercicio fiscal", String.valueOf(fiscalYear), labelStyle, textStyle);

            rowIdx++; // Fila vacía

            // Tabla de importes
            Row tableHeader = sheet.createRow(rowIdx++);
            Cell hConcept = tableHeader.createCell(0);
            hConcept.setCellValue("Concepto");
            hConcept.setCellStyle(headerStyle);

            Cell hAmount = tableHeader.createCell(1);
            hAmount.setCellValue("Importe");
            hAmount.setCellStyle(headerStyle);

            rowIdx = writeAmountRow(sheet, rowIdx++, "Subtotal", subtotal, labelStyle, currencyStyle);
            rowIdx = writeAmountRow(sheet, rowIdx++, "Descuento / Subsidio", discount, labelStyle, currencyStyle);
            rowIdx = writeAmountRow(sheet, rowIdx++, "Recargos", surcharge, labelStyle, currencyStyle);
            rowIdx = writeAmountRow(sheet, rowIdx++, "Total a pagar", totalAmount, labelStyle, totalCurrencyStyle);

            rowIdx++; // Fila vacía
            rowIdx = writeKeyValueRow(sheet, rowIdx++, "Observaciones", observations != null ? observations : "", labelStyle, textStyle);

            // Autoajustar ancho de columnas con margen
            for (int col = 0; col < 2; col++) {
                sheet.autoSizeColumn(col);
                sheet.setColumnWidth(col, sheet.getColumnWidth(col) + 1024);
            }

            try (FileOutputStream fos = new FileOutputStream(outputPath.toFile())) {
                workbook.write(fos);
            }
        }
    }

    private int writeKeyValueRow(Sheet sheet, int rowIndex, String key, String value, CellStyle keyStyle, CellStyle valStyle) {
        Row row = sheet.createRow(rowIndex);
        Cell c0 = row.createCell(0);
        c0.setCellValue(key);
        c0.setCellStyle(keyStyle);

        Cell c1 = row.createCell(1);
        c1.setCellValue(value != null ? value : "");
        c1.setCellStyle(valStyle);
        return rowIndex;
    }

    private int writeAmountRow(Sheet sheet, int rowIndex, String concept, BigDecimal amount, CellStyle labelStyle, CellStyle amountStyle) {
        Row row = sheet.createRow(rowIndex);
        Cell c0 = row.createCell(0);
        c0.setCellValue(concept);
        c0.setCellStyle(labelStyle);

        Cell c1 = row.createCell(1);
        c1.setCellValue(amount != null ? amount.doubleValue() : 0.0);
        c1.setCellStyle(amountStyle);
        return rowIndex;
    }

    private void setBorders(CellStyle style) {
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
    }
}
