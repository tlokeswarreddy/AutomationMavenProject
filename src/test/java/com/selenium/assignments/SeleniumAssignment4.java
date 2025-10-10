package com.selenium.assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumAssignment4 {

	static WebDriver driver = null;

	public static void main(String[] args) {

//      1.Launch Chrome Browser

		driver = new ChromeDriver();

//      2.Maximize the browser window

		driver.manage().window().maximize();

//      3.Launch the application

		driver.get("https://demoqa.com/frames");

//      4.Locate elements
		WebElement mainElement = driver.findElement(By.xpath("//h1[@class='text-center']"));

		driver.switchTo().frame(0);

//      5.Print frame element text
		WebElement frameElement = driver.findElement(By.xpath("//h1[@id='sampleHeading']"));
		System.out.println(frameElement.getText());
		

//      6.Print main window element text

		driver.switchTo().defaultContent();
		System.out.println(mainElement.getText());

//      7.Close browser window

		driver.quit();

	}

}
