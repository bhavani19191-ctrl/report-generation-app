package com.report.app;

public class MainApp {

    public static void main(String[] args) {

        String reportPath = ReportGenerator.generateReport();
        EmailService.sendEmail(reportPath);

        System.out.println("Task completed successfully.");
    }
}