package com.example.dairy.util;

import java.awt.Desktop;
import java.io.File;

public class OpenExcelFile {

    public static void main(String[] args) {
        try {
            File file = new File("RateChart.xlsx"); // same file जी ExcelUtils बनवतो
            if (file.exists()) {
                Desktop.getDesktop().open(file);
                System.out.println("✅ RateChart.xlsx फाईल उघडली गेली!");
            } else {
                System.out.println("⚠️ RateChart.xlsx सापडली नाही.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
