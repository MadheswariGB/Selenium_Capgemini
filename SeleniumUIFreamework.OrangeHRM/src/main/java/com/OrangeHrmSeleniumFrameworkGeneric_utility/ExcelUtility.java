package com.OrangeHrmSeleniumFrameworkGeneric_utility;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
		Workbook wb;
		Sheet sheet;
		String value;
		public void loadExcelFile(String filePath,String sheetName) throws Exception, IOException {
			FileInputStream fis = new FileInputStream(filePath);
			wb = WorkbookFactory.create(fis);
			sheet = wb.getSheet(sheetName);
			
		}
		//read data 
		public String getDataFromSingleCell(int rowNo,int cellNo) throws IOException {
			CellType data=sheet.getRow(rowNo).getCell(cellNo).getCellType();
			
			if(data==CellType.STRING) {
				value = sheet.getRow(rowNo).getCell(cellNo).getStringCellValue();
			}else if(data==CellType.NUMERIC) {
				value = String.valueOf(sheet.getRow(rowNo).getCell(cellNo).getNumericCellValue());
			}
			
			wb.close();
			return value;
		}
		//write data
		public void writeDataInTheCell(String filePath,int rowNo,int cellNo,String data) throws IOException {
			Row row = sheet.getRow(rowNo);
			
			if(row==null) {
				row=sheet.createRow(rowNo);
			}
			Cell cell = row.getCell(cellNo);
			if(cell==null) {
				cell=row.createCell(cellNo);
			}
			cell.setCellValue(data);
			FileOutputStream fos = new FileOutputStream(filePath);
			wb.write(fos);
			fos.close();
		}	
		//Get Entire data using Data properties
		public Object[][] getDataFromExcelSheet() throws IOException{
			int rowNo = sheet.getLastRowNum();
			int columnNo = sheet.getRow(0).getLastCellNum();
			
			Object[][] data =  new Object[rowNo][columnNo];
			for(int i = 1;i<=rowNo;i++) {
				for(int j = 0;j<columnNo;j++) {
					data[i-1][j] = getDataFromSingleCell(i, j);
				}
			}
			return data;
		}

	}




