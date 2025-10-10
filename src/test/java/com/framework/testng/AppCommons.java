package com.framework.testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class AppCommons extends WebCommons {
		
	@BeforeMethod(alwaysRun=true)
	public void EntertheURL() {

		System.out.println("Enter the URL");

	}
	
	@AfterMethod(alwaysRun=true)
	public void LaunchApplication() {

		System.out.println("Launched the Application");

	}

}
