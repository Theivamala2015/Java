package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Excel {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\Muthumani\\IdeaProjects\\Demo\\src\\test\\resourses\\AdhavData.xlsx");
        FileInputStream filestream = new FileInputStream(file);
        Workbook wb = new XSSFWorkbook(filestream);

        Sheet sheet = wb.getSheet("Sheet1");
        Row row = sheet.getRow(1);         // Assumes at least 2 rows
        Cell cell = row.getCell(1);        // Assumes at least 2 columns

        System.out.println("Cell value: " + cell.toString());

        Row row2 = sheet.getRow(2);
        Cell cell2 = row2.getCell(2);
        System.out.println("Row 2 Cell 2 value : "+cell2);

        wb.close();
        filestream.close();
    }
}
