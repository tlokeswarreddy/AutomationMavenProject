package com.creatio.application.test;

import java.util.Properties;

import com.creatio.framework.utilities.PropUtil;

public class ReadProperties {

	public static void main(String[] args) {
		
		Properties aprop=PropUtil.readData("Config.properties");
		
		System.out.println(aprop.getProperty("ApplicationURL"));
		System.out.println(aprop.getProperty("UserName"));
		System.out.println(aprop.getProperty("Password"));
		
		
		Properties bprop=PropUtil.readData("Loki.properties");
		System.out.println(bprop.getProperty("MyName"));
		System.out.println(bprop.getProperty("Birthplace"));

	}

}
