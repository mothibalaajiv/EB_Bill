package com.wipro.eb.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.wipro.eb.bean.EBConsumerBean;

import java.io.FileOutputStream;

public class PdfGenerator {

    public static void generateBill(EBConsumerBean bean, String fileName) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(fileName));
        document.open();

        // Title
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, BaseColor.BLUE);
        Paragraph title = new Paragraph("EB-BILL Calculator by MOTHI BALAAJI V", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        // Subtitle
        Font subFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLDITALIC, BaseColor.DARK_GRAY);
        Paragraph subtitle = new Paragraph("Generated Electricity Bill", subFont);
        subtitle.setAlignment(Element.ALIGN_CENTER);
        document.add(subtitle);

        document.add(new Paragraph(" ")); // empty line
        document.add(new Paragraph(" ")); // spacing

        // Table with 2 columns
        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        // Fonts for table
        Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.WHITE);
        Font dataFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL, BaseColor.BLACK);

        // Add header cells with background color
        addTableHeader(table, "Field", headerFont);
        addTableHeader(table, "Details", headerFont);

        // Add data rows
        addTableRow(table, "Consumer Number", bean.getConsumerNumber(), dataFont);
        addTableRow(table, "Name", bean.getName(), dataFont);
        addTableRow(table, "Units Consumed", String.valueOf(bean.getUnitsConsumed()), dataFont);
        addTableRow(table, "Total Amount", "₹ " + bean.getTotalAmount(), dataFont);

        document.add(table);

        // Footer
        document.add(new Paragraph(" "));
        Font footerFont = new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC, BaseColor.GRAY);
        Paragraph footer = new Paragraph("This bill was generated electronically by EB-BILL Calculator.", footerFont);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
    }

    // Helper method to add header cell
    private static void addTableHeader(PdfPTable table, String text, Font font) {
        PdfPCell header = new PdfPCell(new Phrase(text, font));
        header.setBackgroundColor(BaseColor.DARK_GRAY);
        header.setHorizontalAlignment(Element.ALIGN_CENTER);
        header.setPadding(8f);
        table.addCell(header);
    }

    // Helper method to add normal row
    private static void addTableRow(PdfPTable table, String field, String value, Font font) {
        PdfPCell cell1 = new PdfPCell(new Phrase(field, font));
        cell1.setPadding(6f);
        table.addCell(cell1);

        PdfPCell cell2 = new PdfPCell(new Phrase(value, font));
        cell2.setPadding(6f);
        table.addCell(cell2);
    }
}
