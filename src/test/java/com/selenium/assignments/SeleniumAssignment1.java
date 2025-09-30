package com.selenium.assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SeleniumAssignment1 {
	static WebDriver driver = null;

	public static void main(String[] args) throws InterruptedException {
//      1. Launch browser window(Chrome)  

		driver = new ChromeDriver();

//      2. Maximize the browser window    

		driver.manage().window().maximize();

//      3. Delete all the cookies 

		driver.manage().deleteAllCookies();

//      4. Enter URL and Launch the application (https://parabank.parasoft.com/parabank/index.htm)  
		driver.get("https://parabank.parasoft.com/parabank/index.htm");

//      5. Verify application title (ParaBank | Welcome | Online Banking)

		String actualTitle = driver.getTitle();
		String expectedTitle = "ParaBank | Welcome | Online Banking";
		Assert.assertEquals(actualTitle, expectedTitle);

//      6. Verify application logo // https://parabank.parasoft.com/parabank/images/logo.gif

		WebElement element = driver.findElement(By.xpath("//img[@class='logo']"));
		Assert.assertTrue(element.isDisplayed());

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

//      10. Verify error message is coming

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//p[@class='error']"), 0));
		WebElement error = driver.findElement(By.xpath("//p[@class='error']"));
		Assert.assertTrue(error.isDisplayed());

//      11. Click on Admin page link

		WebElement adminpage = driver.findElement(By.xpath("//ul[@class='leftmenu']//a[@href='admin.htm']"));
		adminpage.click();
//      12. Wait for admin page

		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//h1[@class='title']"), 0));
//      13. Select Data access mode as ' SOAP'

		DataAccessMode("soap");

//      14. Scroll-down till Loan provider

		WebElement loan = driver.findElement(By.xpath("//select[@id='loanProvider']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", loan);

//      15. Select Loan provider as 'Web Service'

		LoanProvider("Web Service");

//      16. Click on Submit button
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
//      17. wait for Successful submission message
		wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath("//p//b[contains(text(),'Settings saved')]"), 0));

//      18. Click on Services Link

		WebElement services = driver.findElement(By.xpath("//ul[@class='leftmenu']//a[@href='services.htm']"));
		services.click();
//      19. Wait for Services page
		wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath("//span[contains(text(),'Bookstore services')]"), 0));
//      20. Scroll-down till Bookstore services
		WebElement bookstore = driver.findElement(By.xpath("//span[contains(text(), 'Bookstore services')]"));
		js.executeScript("arguments[0].scrollIntoView()", bookstore);

//      21. Get total rows, columns in the bookstore service table

		List<WebElement> rows = driver.findElements(By.xpath(
				"//span[@class='heading' and contains(text(), 'Bookstore services')]/following-sibling::table[1]//tr"));
		List<WebElement> columns = driver.findElements(By.xpath(
				"//span[@class='heading' and contains(text(), 'Bookstore services')]/following-sibling::table[1]//tr[1]//td"));

//		22. Get Column headers of book store services table

		for (WebElement col : columns) {

			System.out.println(col.getText());

		}
//      23. Get all the data from book store service table

		for (int r = 1; r <= rows.size(); r++) {

			for (int c = 1; c <= columns.size(); c++) {

				WebElement getrowsandcolumns = driver.findElement(By.xpath(
						"//span[@class='heading' and contains(text(), 'Bookstore services')]/following-sibling::table[1]//tr["
								+ r + "]//td[" + c + "]"));
				System.out.println(getrowsandcolumns.getText());

			}
		}

//      24. Close browser window
		
		driver.quit();

	}

	public static void DataAccessMode(String option) {

		WebElement accessMode = driver.findElement(By.xpath("//input[@type='radio' and @value='" + option + "']"));
		accessMode.click();

	}

	public static void LoanProvider(String option) {

		WebElement provider = driver.findElement(By.xpath("//select[@id='loanProvider']"));
		Select selectprovider = new Select(provider);
		selectprovider.selectByVisibleText(option);

	}

}
