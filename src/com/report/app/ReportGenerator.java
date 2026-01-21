package com.report.app;

import java.io.FileWriter;
import java.io.IOException;

public class ReportGenerator {

    public static String generateReport() {
        String filePath = "report.txt";

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("Employee Report\n");
            writer.write("-----------------\n");
            writer.write("Name: Bhavani\n");
            writer.write("Role: Software Developer\n");
            writer.write("Status: Active\n");

            System.out.println("Report generated successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        return filePath;
    }
}
