package com.selenium.assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class SeleniumAssignment5 {
	
	static ExtentSparkReporter html=null;
	static ExtentReports extent=null;
	static ExtentTest logger=null;
	
	static WebDriver driver=null;


	public static void main(String[] args) throws InterruptedException {
		
		
		html =new ExtentSparkReporter(System.getProperty("user.dir")+"/Reports/Automationreports.html")	;
		extent =new ExtentReports();
		extent.attachReporter(html);
		
		logger=extent.createTest("Verify Browser launch");
		
//      1. Launch browser window(Chrome)  

		driver = new ChromeDriver();
		logger.info("Browser launched successfully");

//      2. Maximize the browser window    

		driver.manage().window().maximize();
		logger.info("Maximized the browser window");

//      3. Delete all the cookies 

		driver.manage().deleteAllCookies();
		
		logger.pass("Deleted all cookies");
		
		extent.flush();
		
		logger=extent.createTest("Verify Application launch");

//      4. Enter URL and Launch the application (https://parabank.parasoft.com/parabank/index.htm)  
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		logger.info("URL enterted and launced successfully");

//      5. Verify application title (ParaBank | Welcome | Online Banking)

		String actualTitle = driver.getTitle();
		String expectedTitle = "ParaBank | Welcome | Online Banking";
		Assert.assertEquals(actualTitle, expectedTitle);
		logger.pass("Application title is verified");
	

//      6. Verify application logo // https://parabank.parasoft.com/parabank/images/logo.gif

		WebElement element = driver.findElement(By.xpath("//img[@class='logo']"));
		Assert.assertTrue(element.isDisplayed());
		logger.pass("Logo is verified");
		logger.addScreenCaptureFromPath(takeElementcreenshot(element,"logo.png"));
		
		extent.flush();

//      7. Verify application caption (Experience the difference)
		WebElement caption = driver.findElement(By.xpath("//p[@class='caption']"));
		String actualCaptionTitle = caption.getText();
		String expectedCaptionTitle = "Experience the difference";
		Assert.assertEquals(actualCaptionTitle, expectedCaptionTitle);

//      8. Enter Invalid credentials in Username and Password textboxes

		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		username.clear();
		username.sendKeys("invalidusername");
		password.clear();
		password.sendKeys("");
		

//      9. Verify button label (LOG IN) and Click on Login Button

		WebElement label = driver.findElement(By.xpath("//div[@class='login']//input[@type='submit']"));
		String actualLable = label.getAttribute("value");
		String expectedLabel = "LOG IN";
		Assert.assertEquals(actualLable.toUpperCase(), expectedLabel);

		WebElement login = driver.findElement(By.xpath("//div[@class='login']//input[@type='submit']"));
		login.click();
		
		logger=extent.createTest("Verify login failed");
		

//      10. Verify error message is coming

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//p[@class='error']"), 0));
		WebElement error = driver.findElement(By.xpath("//p[@class='error']"));
		Assert.assertTrue(error.isDisplayed());
		logger.fail("Login is failed");
		extent.flush();		
		
		takeWindowscreenshot(driver,"window.png");

	}

	public static String takeWindowscreenshot(WebDriver driver, String nameandformat) {

		String filePath = System.getProperty("user.dir") + "/Screenshots/" + nameandformat;

		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(screenshot, new File(filePath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return filePath;

	}
	
	public static String takeElementcreenshot(WebElement element, String nameandformat) {

		String filePath = System.getProperty("user.dir") + "/Screenshots/" + nameandformat;

		File screenshot = element.getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(screenshot, new File(filePath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return filePath;

	}
}
