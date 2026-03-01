package com.housing.analysis.service;

import com.housing.analysis.model.Property;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.opencsv.CSVWriter;
import org.springframework.stereotype.Service;

import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ExportService {

    private static final String[] CSV_HEADERS = {
            "ID", "Square Footage", "Bedrooms", "Bathrooms", "Year Built",
            "Lot Size", "Distance to City Center", "School Rating", "Price"
    };

    public void writeCsv(List<Property> properties, OutputStream out) throws Exception {
        try (CSVWriter writer = new CSVWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8))) {
            writer.writeNext(CSV_HEADERS);
            for (Property p : properties) {
                writer.writeNext(new String[]{
                        String.valueOf(p.getId()),
                        String.valueOf(p.getSquareFootage()),
                        String.valueOf(p.getBedrooms()),
                        String.valueOf(p.getBathrooms()),
                        String.valueOf(p.getYearBuilt()),
                        String.valueOf(p.getLotSize()),
                        String.valueOf(p.getDistanceToCityCenter()),
                        String.valueOf(p.getSchoolRating()),
                        String.format("%.2f", p.getPrice())
                });
            }
        }
    }

    public void writePdf(List<Property> properties, OutputStream out) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, out);
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        document.add(new Paragraph("Property Market Data", titleFont));
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(CSV_HEADERS.length);
        table.setWidthPercentage(100);

        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);
        for (String header : CSV_HEADERS) {
            PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }

        Font bodyFont = FontFactory.getFont(FontFactory.HELVETICA, 8);
        for (Property p : properties) {
            table.addCell(new Phrase(String.valueOf(p.getId()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getSquareFootage()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getBedrooms()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getBathrooms()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getYearBuilt()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getLotSize()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getDistanceToCityCenter()), bodyFont));
            table.addCell(new Phrase(String.valueOf(p.getSchoolRating()), bodyFont));
            table.addCell(new Phrase(String.format("$%,.2f", p.getPrice()), bodyFont));
        }

        document.add(table);
        document.close();
    }
}
