package com.selenium.assignments;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumAssignment3 {

	static WebDriver driver = null;

	public static void main(String[] args) throws InterruptedException {
//      1. Launch browser window(Chrome)  

		driver = new ChromeDriver();

//      2. Maximize the browser window    

		driver.manage().window().maximize();

//      3. Delete all the cookies 

		driver.manage().deleteAllCookies();

//      4. Enter URL and Launch the application (https://demoqa.com/automation-practice-form)  

		driver.get("https://demoqa.com/alerts");

//      4.Locate Alert buttons

		WebElement alertButton = driver.findElement(By.xpath("//button[@id='alertButton']"));
		WebElement timerAlertButton = driver.findElement(By.xpath("//button[@id='timerAlertButton']"));
		WebElement confirmButton = driver.findElement(By.xpath("//button[@id='confirmButton']"));
		WebElement promtButton = driver.findElement(By.xpath("//button[@id='promtButton']"));

//      5.Launch Information alert
		alertButton.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.alertIsPresent());

//      6.Print Alert message

		Alert alertmessage = driver.switchTo().alert();

		System.out.println(alertmessage.getText());

//      7.Click on OK button

		alertmessage.accept();

//      8.Launch confirmation alert

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeAsyncScript("arguments[0].click()", confirmButton);

//      9.Print Alert message
		wait.until(ExpectedConditions.alertIsPresent());
		alertmessage = driver.switchTo().alert();
		System.out.println(alertmessage.getText());

//      10.Click on Cancel button
		alertmessage.dismiss();
		

//      11.Launch prompt alert with dialog box alert
		js.executeAsyncScript("arguments[0].click()", promtButton);

//      12.Print message
		wait.until(ExpectedConditions.alertIsPresent());
		alertmessage = driver.switchTo().alert();
		System.out.println(alertmessage.getText());

//      13.Enter Text in Alert

		alertmessage.sendKeys("Lokeswara Reddy");

//      14.Click on OK button
		alertmessage.accept();
		driver.quit();

	}

}
