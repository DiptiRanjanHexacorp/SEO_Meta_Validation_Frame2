package utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import models.ComparisonResult;
import models.MetaData;

public class ExcelReportGenerator {

    public static void generateReport(List<ComparisonResult> results)
            throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("SEO Comparison");

        int rowNum = 0;

        // Header Row
        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("Page Name");
        header.createCell(1).setCellValue("Staging URL");
        header.createCell(2).setCellValue("Production URL");
        header.createCell(3).setCellValue("Field");
        header.createCell(4).setCellValue("Staging Value");
        header.createCell(5).setCellValue("Production Value");
        header.createCell(6).setCellValue("Status");

        for (ComparisonResult result : results) {

            MetaData staging = result.getStagingData();
            MetaData production = result.getProductionData();

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Title",
                    staging.getTitle(),
                    production.getTitle());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Meta Description",
                    staging.getMetaDescription(),
                    production.getMetaDescription());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Canonical",
                    staging.getCanonical(),
                    production.getCanonical());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Robots",
                    staging.getRobots(),
                    production.getRobots());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "OG Title",
                    staging.getOgTitle(),
                    production.getOgTitle());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "OG Description",
                    staging.getOgDescription(),
                    production.getOgDescription());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "OG URL",
                    staging.getOgUrl(),
                    production.getOgUrl());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "OG Image",
                    staging.getOgImage(),
                    production.getOgImage());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Twitter Title",
                    staging.getTwitterTitle(),
                    production.getTwitterTitle());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Twitter Description",
                    staging.getTwitterDescription(),
                    production.getTwitterDescription());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "Twitter Image",
                    staging.getTwitterImage(),
                    production.getTwitterImage());

            rowNum = addRow(
                    sheet,
                    rowNum,
                    result.getPageName(),
                    result.getStagingUrl(),
                    result.getProductionUrl(),
                    "H1",
                    staging.getH1(),
                    production.getH1());
        }

        for (int i = 0; i <= 6; i++) {
            sheet.autoSizeColumn(i);
        }

        FileOutputStream out =
                new FileOutputStream("SEO_Comparison_Report.xlsx");

        workbook.write(out);
        out.close();
        workbook.close();

        System.out.println("SEO Comparison Report Generated Successfully");
    }

    private static int addRow(
            Sheet sheet,
            int rowNum,
            String pageName,
            String stagingUrl,
            String productionUrl,
            String field,
            String staging,
            String production) {

        Row row = sheet.createRow(rowNum++);

        row.createCell(0).setCellValue(
                pageName == null ? "" : pageName);

        row.createCell(1).setCellValue(
                stagingUrl == null ? "" : stagingUrl);

        row.createCell(2).setCellValue(
                productionUrl == null ? "" : productionUrl);

        row.createCell(3).setCellValue(
                field == null ? "" : field);

        row.createCell(4).setCellValue(
                staging == null ? "" : staging);

        row.createCell(5).setCellValue(
                production == null ? "" : production);

        row.createCell(6).setCellValue(
                compare(staging, production));

        return rowNum;
    }

    private static String compare(String staging,
                                  String production) {

        if (staging == null && production == null) {
            return "PASS";
        }

        if (staging == null || production == null) {
            return "FAIL";
        }

        return staging.trim()
                .equalsIgnoreCase(production.trim())
                ? "PASS"
                : "FAIL";
    }
}