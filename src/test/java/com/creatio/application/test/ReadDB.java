package com.creatio.application.test;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.creatio.framework.utilities.DBUtil;

public class ReadDB {

	public static void main(String[] args) throws SQLException {

		List<Map<String, String>> data = DBUtil.readData("SELECT\n" + "	upper(F1.TITLE) AS MOVIENAME,\n"
				+ "	upper(F3.NAME) AS CATEGORY,\n" + "	F4.NAME AS MOVIELANGUAGE\n" + "FROM\n" + "	FILM AS F1\n"
				+ "	JOIN FILM_CATEGORY AS F2 ON F1.FILM_ID = F2.FILM_ID\n"
				+ "	JOIN CATEGORY AS F3 ON F3.CATEGORY_ID = F2.CATEGORY_ID\n"
				+ "	JOIN LANGUAGE AS F4 ON F1.LANGUAGE_ID = F4.LANGUAGE_ID\n" + "WHERE\n" + "	F3.name = 'Horror'\n"
				+ "	AND F4.NAME = 'English'\n" + "ORDER BY\n" + "	F1.TITLE ASC\n" + "LIMIT\n" + "	10");

		System.out.println(data.get(1).get("category"));

		for (Map<String, String> row : data) {

			System.out.println(row.get("movielanguage"));

		}

	}

}
