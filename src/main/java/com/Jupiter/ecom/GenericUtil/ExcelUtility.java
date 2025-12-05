package com.Jupiter.ecom.GenericUtil;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ExcelUtility {

	@DataProvider(name = "MultiData")
	public Object[][] getmultiDataFromExcel() throws IOException {
		FileInputStream fis = new FileInputStream("./testdata/excel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rowcount = sh.getLastRowNum();
		int colcount = sh.getRow(0).getLastCellNum();
		Object[][] arr = new Object[rowcount][colcount];
		for(int i=0;i<rowcount;i++) {
			for(int j=0;j<colcount;j++) {
				arr[i][j]= sh.getRow(i+1).getCell(j).toString();
			}
		}
		return arr;
	}
	
	
}
