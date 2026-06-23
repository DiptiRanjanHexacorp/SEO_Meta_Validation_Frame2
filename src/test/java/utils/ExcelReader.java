package utils;

import models.UrlPair;
import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static List<UrlPair> getUrlPairs() throws Exception {

        List<UrlPair> urls = new ArrayList<>();

        FileInputStream fis =
                new FileInputStream(
                        "C:\\Users\\dipti.ranjandash\\eclipse-workspace\\com.metatagsscriptfull\\URL_Information_Sheet.xlsx");

        Workbook workbook =
                WorkbookFactory.create(fis);

        Sheet sheet = workbook.getSheetAt(0);

        for(int i=1;i<=sheet.getLastRowNum();i++) {

            Row row = sheet.getRow(i);

            urls.add(
                new UrlPair(
                    row.getCell(0).getStringCellValue(),
                    row.getCell(1).getStringCellValue(),
                    row.getCell(2).getStringCellValue()
                )
            );
        }

        workbook.close();

        return urls;
    }
}