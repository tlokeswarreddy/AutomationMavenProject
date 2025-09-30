package com.selenium.assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumAssignment2 {
	static WebDriver driver = null;

	public static void main(String[] args) throws InterruptedException {
//      1. Launch browser window(Chrome)  

		driver = new ChromeDriver();

//      2. Maximize the browser window    

		driver.manage().window().maximize();

//      3. Delete all the cookies 

		driver.manage().deleteAllCookies();

//      4. Enter URL and Launch the application (https://demoqa.com/automation-practice-form)  

		driver.get("https://demoqa.com/automation-practice-form");

//      5. Wait for Page-load

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//h1[text()='Practice Form']"), 0));
		WebElement pagevisible = driver.findElement(By.xpath("//h5[text()='Student Registration Form']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", pagevisible);

//      6. Enter First name and Last name    
		WebElement firstName = driver.findElement(By.xpath("//input[@id='firstName']"));
		WebElement lastName = driver.findElement(By.xpath("//input[@id='lastName']"));
		firstName.clear();
		firstName.sendKeys("Lokeswara");
		lastName.clear();
		lastName.sendKeys("Reddy");

//      7. Enter Email     

		WebElement email = driver.findElement(By.xpath("//input[@id='userEmail']"));
		email.clear();
		email.sendKeys("lokeshwarareddy511@gmail.com");

//      8. Select Gender (Female) 

		selectGender("Female");

//      9. Enter mobile number   
		WebElement mobilenumber = driver.findElement(By.xpath("//input[@id='userNumber']"));
		mobilenumber.clear();
		mobilenumber.sendKeys("9066981101");
//      10.Select DOB (1-Feb-1991)  

		selectDob("26", "June", "1992");

//      11.Search and Select Computer Science   

		selectSubject("Computer Science");
//      12.Select Hobbies as Sports and Reading 

		String[] hobbies = { "Sports", "Reading" };
		selecthobbies(hobbies);

//      13.Upload photo   
//      14. Wait till window open to upload the file               
//      15. Upload file               
//      16. Wait till file upload  

		String uploadfile = System.getProperty("user.dir") + "/File/image.png";
		uploadPhoto(uploadfile);

//      17.Submit Details      
		WebElement submit = driver.findElement(By.xpath("//button[@id='submit']"));
		submit.click();

//      18. Close browser window

		driver.quit();

	}

	public static void selectGender(String option) {

		WebElement gender = driver.findElement(By.xpath("//input[@name='gender' and @value='" + option + "']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", gender);

	}

	public static void selectDob(String date, String month, String year) {

		By dob = By.xpath("//input[@id='dateOfBirthInput']");
		WebElement dobmain = driver.findElement(dob);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(dob, 0));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", dobmain);
		// select Month
		By byMonth = By.xpath("//select[@class='react-datepicker__month-select']");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(byMonth, 0));
		WebElement dobMonth = driver.findElement(byMonth);
		Select selectMonth = new Select(dobMonth);
		selectMonth.selectByVisibleText(month);

		// select year
		By byYear = By.xpath("//select[@class='react-datepicker__year-select']");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(byYear, 0));
		WebElement dobYear = driver.findElement(byYear);
		Select selectYear = new Select(dobYear);
		selectYear.selectByVisibleText(year);

		// select date
		By bydate = By.xpath("//div[contains(@aria-label,'" + month + "')]");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(bydate, 0));
		WebElement dobdate = driver
				.findElement(By.xpath("//div[contains(@aria-label,'" + month + "') and text()='" + date + "']"));
		dobdate.click();

	}

	public static void selectSubject(String subjectName) {

		WebElement subjects = driver.findElement(By.xpath("//div[contains(@class, 'subjects-auto-complete__value')]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", subjects);
		Actions actionsubject = new Actions(driver);
		actionsubject.sendKeys(subjects, subjectName).perform();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath("//div[contains(text(), '" + subjectName + "')]"), 0));
		WebElement suggestion = driver.findElement(By.xpath("//div[contains(text(), '" + subjectName + "')]"));
		js.executeScript("arguments[0].click()", suggestion);

	}

	public static void selecthobbies(String[] hobbies) {

		for (String hobby : hobbies) {

			WebElement element = driver.findElement(By.xpath("//label[contains(text(), '" + hobby + "')]"));
			if (!element.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click()", element);
			}
		}

	}

	public static void uploadPhoto(String filePath) {

		WebElement photo = driver.findElement(By.xpath("//input[@id='uploadPicture']"));
		System.out.println(filePath);
		photo.sendKeys(filePath);

	}

}
