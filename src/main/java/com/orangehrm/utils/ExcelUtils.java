package com.orangehrm.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * ExcelUtils — reads test data from .xlsx files.
 * Used by @DataProvider methods to supply data-driven test cases.
 */
public class ExcelUtils {

    private static final Logger log = LogManager.getLogger(ExcelUtils.class);

    private ExcelUtils() { }


    public static Object[][] getTestData(String filePath, String sheetName) {
        log.info("Reading Excel: file={}, sheet={}", filePath, sheetName);

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook   = new XSSFWorkbook(fis)) {

            Sheet sheet  = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in " + filePath);
            }

            int totalRows = sheet.getLastRowNum();         // excludes header
            int totalCols = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[totalRows][totalCols];

            for (int i = 1; i <= totalRows; i++) {       // row 0 = header
                Row row = sheet.getRow(i);
                if (row == null) continue;

                for (int j = 0; j < totalCols; j++) {
                    Cell cell = row.getCell(j);
                    data[i - 1][j] = getCellValue(cell);
                }
            }

            log.info("Read {} data rows from sheet '{}'", totalRows, sheetName);
            return data;

        } catch (IOException e) {
            log.error("Error reading Excel file: {}", e.getMessage());
            throw new RuntimeException("Failed to read Excel: " + filePath, e);
        }
    }


    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING  -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            default      -> "";
        };
    }
}
