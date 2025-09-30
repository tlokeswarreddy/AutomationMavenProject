package com.creatio.application.test;

import java.util.List;
import java.util.Map;

import com.creatio.framework.utilities.ExcelUtil;

public class AssigmentExcelsheets {

	public static void main(String[] args) {

		List<Map<String, String>> studentDetails = ExcelUtil.readData("CollectionsAssignment.xlsx", "StudentDetails");

		List<Map<String, String>> employeeDetails = ExcelUtil.readData("CollectionsAssignment.xlsx", "EmployeeDetails");

		List<Map<String, String>> productDetails = ExcelUtil.readData("CollectionsAssignment.xlsx", "ProductDetails");

		System.out.println(productDetails.get(1).get("Supplier"));
		
	}

}
