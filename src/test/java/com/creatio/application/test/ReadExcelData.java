package com.creatio.application.test;

import java.util.List;
import java.util.Map;

import com.creatio.framework.utilities.ExcelUtil;

public class ReadExcelData {

	public static void main(String[] args) {
		List<Map<String, String>> userData = ExcelUtil.readData("TestData_1.xlsx", "tabName");

		// System.out.println(red.get(0));

		String[][] data = ExcelUtil.readExcelData("TestData_1.xlsx", "tabName");

		// System.out.println(data.length);

		 System.out.println(data[0].length);

		for (int i = 0; i < data.length; i++) {

			for (int j = 0; j < data[i].length; j++) {
				String map = data[i][j];
				System.out.println(map);
			}

		}

	}

}
