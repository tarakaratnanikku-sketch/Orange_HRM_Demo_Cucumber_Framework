package com.orangehrm.utils;

import java.io.File;

public class ReportPrinter {

    public static void printReportLink() {

        String reportPath = "target/cucumber-report/cucumber.html";
        File reportFile = new File(reportPath);

        System.out.println("\n========================================");
        if (reportFile.exists()) {
            String reportUrl =
                    "file:///" + reportFile.getAbsolutePath().replace("\\", "/");

            System.out.println(" CUCUMBER REPORT GENERATED ");
            System.out.println(" Open Report: " + reportUrl);
        } else {
            System.out.println(" CUCUMBER REPORT NOT FOUND ");
        }
        System.out.println("========================================\n");
    }
}
