package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

	public static Workbook workbook;
	public static Sheet sheet;

	// load excel file
	public static void setExcelFile(String filePath, String sheetName) throws IOException {

		FileInputStream file = new FileInputStream(filePath);
		workbook = WorkbookFactory.create(file);
		sheet = workbook.getSheet(sheetName);

	}

	// get number of rows
	public static int getRowCount() {
		return sheet.getPhysicalNumberOfRows();
	}

	// get number of columns
	public static int getColCount() {
		return sheet.getRow(0).getPhysicalNumberOfCells();
	}

	// read cell data
	public static String getCellData(int rowNum, int colNum) {

		Cell cell = sheet.getRow(rowNum).getCell(colNum);
		if (cell.getCellType() == CellType.STRING) {
			return cell.getStringCellValue();
		} else if (cell.getCellType() == CellType.NUMERIC) {
			return String.valueOf((int) cell.getNumericCellValue());
		} else
			return "";
	}

	// fetch data in 2D array format
	public static Object[][] fetchData(String filePath, String sheetName) throws IOException {
		setExcelFile(filePath, sheetName);
		int rowCount = getRowCount();
		int colCount = getColCount();

		Object data[][] = new Object[rowCount - 1][colCount];

		for (int i = 1; i < rowCount; i++) {
			for (int j = 0; j < colCount; j++) {
				data[i - 1][j] = getCellData(i, j);
			}
		}
		return data;
	}

}
