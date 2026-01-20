package com.example.dairy.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;

public class ExcelUtils {

    private static final String FILE_PATH = "RateChart.xlsx";

    // ================================================================================
    //  FULL RATE CHART – Image 1 सारखा 100% तंतोतंत Output
    // ================================================================================
    public static File generateFullRateChart(double milkRate, double fatDiff, double snfDiff) {

        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("दरपत्रक");

            // ======= FONT STYLES =======
            Font boldFont = workbook.createFont();
            boldFont.setBold(true);

            // ======= HEADER STYLE =======
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(boldFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // ======= NORMAL CELL STYLE =======
            CellStyle cellStyle = workbook.createCellStyle();
            cellStyle.setAlignment(HorizontalAlignment.CENTER);
            cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            cellStyle.setBorderBottom(BorderStyle.THIN);
            cellStyle.setBorderTop(BorderStyle.THIN);
            cellStyle.setBorderLeft(BorderStyle.THIN);
            cellStyle.setBorderRight(BorderStyle.THIN);

            // ======= HEADER ROW (मराठी) =======
            Row header = sheet.createRow(0);
            String[] cols = {"फॅट", "एस.एन.एफ", "फॅट फरक", "एस.एन.एफ फरक", "दूध दर"};

            for (int i = 0; i < cols.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(cols[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 4500);
            }

            // ======= BASE VALUES =======
            double baseFat = 3.0;
            double baseSnf = 7.0;

            int rowIndex = 1;

            // ================================
            //   EXACT FAT = 3.0 ते 10.0 (स्टेप 0.1)
            //   EXACT SNF = 7.0 ते 10.0 (स्टेप 0.1)
            // ================================
            for (double fat = 3.0; fat <= 10.0; fat += 0.1) {
                for (double snf = 7.0; snf <= 10.0; snf += 0.1) {

                    Row row = sheet.createRow(rowIndex++);

                    // फॅट
                    Cell c1 = row.createCell(0);
                    c1.setCellValue(round(fat, 1));
                    c1.setCellStyle(cellStyle);

                    // SNF
                    Cell c2 = row.createCell(1);
                    c2.setCellValue(round(snf, 1));
                    c2.setCellStyle(cellStyle);

                    // फॅट फरक (फॅट - baseFat)
                    Cell c3 = row.createCell(2);
                    c3.setCellValue(round((fat - baseFat), 2));
                    c3.setCellStyle(cellStyle);

                    // SNF फरक (snf - baseSnf)
                    Cell c4 = row.createCell(3);
                    c4.setCellValue(round((snf - baseSnf), 2));
                    c4.setCellStyle(cellStyle);

                    // दूध दर = base + (fatDiff * फरक) + (snfDiff * फरक)
                    double rate =
                            milkRate +
                            ( (fat - baseFat) * fatDiff ) +
                            ( (snf - baseSnf) * snfDiff );

                    Cell c5 = row.createCell(4);
                    c5.setCellValue(round(rate, 2));
                    c5.setCellStyle(cellStyle);
                }
            }

            // ======= SAVE FILE =======
            File file = new File(FILE_PATH);
            FileOutputStream fos = new FileOutputStream(file);
            workbook.write(fos);
            fos.close();
            workbook.close();

            System.out.println("📌 Excel तयार झाले (Image-1 सारखेच)!");
            return file;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ====================
    // ROUND FUNCTION
    // ====================
    private static double round(double val, int precision) {
        double factor = Math.pow(10, precision);
        return Math.round(val * factor) / factor;
    }


    // फाईल फक्त ओपन करण्यासाठी
    public static File generateFullRateChart() {
        File file = new File(FILE_PATH);
        return file.exists() ? file : null;
    }
}
