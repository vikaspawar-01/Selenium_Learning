package DataDriven.ExcleFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class TestFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream file = new FileInputStream("C://Users//pawar.abhang//Desktop//datademo.xls");
		HSSFWorkbook workbook = new HSSFWorkbook(file);
		int sheets = workbook.getNumberOfSheets();
		for (int i = 0; i < sheets; i++) {
			if (workbook.getSheetName(i).equalsIgnoreCase("loginData")) {
				HSSFSheet sheet = workbook.getSheetAt(i);
				// identify test cases columns by scanning the entire row
				Iterator<Row> rows = sheet.iterator(); // sheet is collection of row
				Row firstrow = rows.next();
				Iterator<Cell> ce = firstrow.cellIterator(); // row is collection of cell
				int k = 0;
				int column=0;
				while (ce.hasNext()) {
					Cell value = ce.next();
					if (value.getStringCellValue().equalsIgnoreCase("TestCases")) { 

						column = k;
					}
					k++;
				}
				System.out.println(column);
				
				while (rows.hasNext()) {
					Row r = rows.next();
                    Cell testCaseCell = r.getCell(column);
                    System.out.println("TestCase Name: " + testCaseCell.getStringCellValue());
				}
			}
		}
	}

}
