package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class ExcelReportUtil {

    static Workbook workbook = new XSSFWorkbook();
    static Sheet sheet = workbook.createSheet("Evaluation");
    static int rowCount = 0;

    static {
        Row header = sheet.createRow(rowCount++);
        header.createCell(0).setCellValue("Query");
        header.createCell(1).setCellValue("Expected");
        header.createCell(2).setCellValue("Actual Response");
        header.createCell(3).setCellValue("Response Time (sec)");
        header.createCell(4).setCellValue("Responsiveness");
        header.createCell(5).setCellValue("Accuracy");
    }

    public static void writeResult(String query,
                                   String expected,
                                   String actual,
                                   long time,
                                   String responsiveness,
                                   String accuracy) {

        Row row = sheet.createRow(rowCount++);
        row.createCell(0).setCellValue(query);
        row.createCell(1).setCellValue(expected);
        row.createCell(2).setCellValue(actual);
        row.createCell(3).setCellValue(time);
        row.createCell(4).setCellValue(responsiveness);
        row.createCell(5).setCellValue(accuracy);
    }

    public static void saveReport() {
        try {
            FileOutputStream out = new FileOutputStream("ChatbotEvaluationReport.xlsx");
            workbook.write(out);
            workbook.close();
            out.close();
            System.out.println("Excel Report Generated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}