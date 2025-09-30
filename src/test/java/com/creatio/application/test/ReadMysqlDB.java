package com.creatio.application.test;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.creatio.framework.utilities.MysqlDBUtil;

public class ReadMysqlDB {

	public static void main(String[] args) throws SQLException {
		
		List<Map<String, String>> data=MysqlDBUtil.readData("select * from srz_meta;");
		
		//System.out.println(data);
		
			
		for(Map<String, String> row:data) {
			
			System.out.println(row.get("name"));
			
			
		}

	}

}
