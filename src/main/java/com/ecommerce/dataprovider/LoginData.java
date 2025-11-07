package com.ecommerce.dataprovider;

import org.testng.annotations.DataProvider;

import com.ecommerce.utilites.ReadExcelFile;

public class LoginData {

	
	@DataProvider(name = "LoginDataProvider")
	public String[][] LoginDataProvider() {
	    String fileName = System.getProperty("user.dir") + "/TestData/EcommerceTestData.xlsx";
	    String sheetName = "LoginTestData";

	    try {
	        int ttlRows = ReadExcelFile.getRowCount(fileName, sheetName);
	        int ttlColumns = ReadExcelFile.getColCount(fileName, sheetName);

	        String[][] data = new String[ttlRows - 1][ttlColumns];

	        for (int i = 1; i < ttlRows; i++) {
	            for (int j = 0; j < ttlColumns; j++) {
	                data[i - 1][j] = ReadExcelFile.getCellValue(fileName, sheetName, i, j);
	            }
	        }

	        return data;

	    } catch (Exception e) {
	        e.printStackTrace(); // You may also log this
	        return new String[0][0]; // Return empty to prevent test crash
	    }
	}

}
