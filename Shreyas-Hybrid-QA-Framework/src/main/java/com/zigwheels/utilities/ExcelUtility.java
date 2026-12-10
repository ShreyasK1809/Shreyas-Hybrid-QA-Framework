package com.zigwheels.utilities;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Apache POI utility for reading Excel (.xlsx) test data for TestNG DataProviders.
 */
public final class ExcelUtility {

    private ExcelUtility() {
    }

    public static Object[][] getSheetData(String filePath, String sheetName) {
        List<Map<String, String>> rows = getSheetDataAsMaps(filePath, sheetName);
        if (rows.isEmpty()) {
            return new Object[0][0];
        }
        int colCount = rows.get(0).size();
        Object[][] data = new Object[rows.size()][colCount];
        for (int i = 0; i < rows.size(); i++) {
            int j = 0;
            for (String value : rows.get(i).values()) {
                data[i][j++] = value;
            }
        }
        return data;
    }

    public static List<Map<String, String>> getSheetDataAsMaps(String filePath, String sheetName) {
        List<Map<String, String>> records = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in " + filePath);
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                return records;
            }

            int colCount = headerRow.getLastCellNum();
            List<String> headers = new ArrayList<>();
            for (int c = 0; c < colCount; c++) {
                headers.add(formatter.formatCellValue(headerRow.getCell(c)).trim());
            }

            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) {
                    continue;
                }
                Map<String, String> rowMap = new LinkedHashMap<>();
                boolean hasNonEmpty = false;
                for (int c = 0; c < colCount; c++) {
                    Cell cell = row.getCell(c);
                    String val = cell == null ? "" : formatter.formatCellValue(cell).trim();
                    if (!val.isEmpty()) {
                        hasNonEmpty = true;
                    }
                    rowMap.put(headers.get(c), val);
                }
                if (hasNonEmpty) {
                    records.add(rowMap);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read Excel test data from " + filePath, e);
        }
        return records;
    }
}
