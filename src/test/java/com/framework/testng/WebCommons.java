package com.framework.testng;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class WebCommons {
	
	@BeforeSuite(alwaysRun=true)
	public void LaunchBrowser() {

		System.out.println("Launched the Browser");

	}
	@AfterSuite(alwaysRun=true)
	public void ClosetheBrowser() {

		System.out.println("Close the Browser");

	}
}
