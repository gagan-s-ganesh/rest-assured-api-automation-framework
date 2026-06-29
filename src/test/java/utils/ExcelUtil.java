package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	private static final String FILE_PATH = "src/test/resources/BookingData.xlsx";

	public static String getCellData(String sheetName, int rowNum, int colNum) throws IOException {

		FileInputStream fis = new FileInputStream(FILE_PATH);
		Workbook workbook = new XSSFWorkbook(fis);

		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rowNum);

		Cell cell = row.getCell(colNum);

		DataFormatter formatter = new DataFormatter();
		String value = formatter.formatCellValue(cell);

		workbook.close();
		fis.close();

		return value;
	}

	public static Object[][] getBookingData(String sheetName) throws IOException {

		DataFormatter formatter = new DataFormatter();

		FileInputStream fis = new FileInputStream(FILE_PATH);
		Workbook workbook = new XSSFWorkbook(fis);

		Sheet sheet = workbook.getSheet(sheetName);

		int lastRow = sheet.getLastRowNum();

		List<Object[]> data = new ArrayList<>();

		for (int i = 1; i <= lastRow; i++) {

			Row row = sheet.getRow(i);

			String run = formatter.formatCellValue(row.getCell(1)).trim();

			if (!run.equalsIgnoreCase("Y")) {
				continue;
			}

			data.add(new Object[] {
					  i, // Excel row number
					formatter.formatCellValue(row.getCell(2)), // firstname
					formatter.formatCellValue(row.getCell(3)), // lastname
					formatter.formatCellValue(row.getCell(4)), // totalprice
					formatter.formatCellValue(row.getCell(5)), // depositpaid
					formatter.formatCellValue(row.getCell(6)), // checkin
					formatter.formatCellValue(row.getCell(7)), // checkout
					formatter.formatCellValue(row.getCell(8)), // additionalneeds
					formatter.formatCellValue(row.getCell(9)) // expectedStatus
			});
		}

		workbook.close();
		fis.close();

		return data.toArray(new Object[0][]);
	}
	public static void writeCellData(
	        String sheetName,
	        int rowNum,
	        int colNum,
	        String value) throws IOException {

	    FileInputStream fis = new FileInputStream(FILE_PATH);
	    Workbook workbook = new XSSFWorkbook(fis);

	    Sheet sheet = workbook.getSheet(sheetName);
	    Row row = sheet.getRow(rowNum);

	    if (row == null) {
	        row = sheet.createRow(rowNum);
	    }

	    Cell cell = row.getCell(colNum);

	    if (cell == null) {
	        cell = row.createCell(colNum);
	    }

	    cell.setCellValue(value);

	    fis.close();

	    FileOutputStream fos = new FileOutputStream(FILE_PATH);
	    workbook.write(fos);

	    fos.close();
	    workbook.close();
	}
}