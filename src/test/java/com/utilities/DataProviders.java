package com.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "loginDatas")
	public String[][] getData() throws IOException {

		String path = ".//TestData//Automation.1.xlsx";
		ExcelUtilities xcel = new ExcelUtilities(path);

		int totalRows = xcel.getRowCount("Sheet1"); // last row index
		int totalCols = xcel.getCellCount("Sheet1", 0); // header row
		System.out.println("Total Cols = " + totalCols);

		String loginData[][] = new String[totalRows][totalCols];

		for (int i = 1; i <= totalRows; i++) { // 👈 IMPORTANT
			for (int j = 0; j < totalCols; j++) {
				loginData[i - 1][j] = xcel.getCellData("Sheet1", i, j);
			}
		}

		return loginData;
	}


	
	}


