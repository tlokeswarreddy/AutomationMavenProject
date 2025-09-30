package com.selenium.basics;

import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class BrowserActions {

	public static void main(String[] args) {

		// 1. Launch the browser window

		WebDriver driver = new ChromeDriver();

		// 2. Minimize the browser window

		driver.manage().window().minimize();

		// 3. Maximize to specific Resolution(800x400)

		driver.manage().window().setSize(new Dimension(800, 400));

		// 4. Maximize the browser window

		driver.manage().window().maximize();

		// 5. delete all browser cookies

		driver.manage().deleteAllCookies();

		// 6. Enter the URL and launch the application

		driver.get("https://www.google.co.in/");

		// 7. Verify the application title

		String actualTitle = driver.getTitle();

		String expectedTitle = "Google";

		Assert.assertEquals(actualTitle, expectedTitle);
		// 8. Navigate to different application

		driver.navigate().to("https://www.selenium.dev/");

		driver.navigate().to("https://www.selenium.dev/downloads/");

		// 9. go back to prevoius application

		driver.navigate().back();

		// 10. Movie forward to next application

		driver.navigate().forward();

		// 11. Refresh the application

		driver.navigate().refresh();

		// 12. Collect the main window id

		String mainWindowid = driver.getWindowHandle();
		System.out.println(mainWindowid);

		// 13. Launch the new tab and launch the application in new
		// tab(https://parabank.parasoft.com/parabank)
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://parabank.parasoft.com/parabank");

		// 14. Switch back to main window
		driver.switchTo().window(mainWindowid);

		// 15. Launch the new window and launch the application in new
		// window(https://parabank.parasoft.com/parabank)

		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://parabank.parasoft.com/parabank");

		// 16. Switch back to main window
		driver.switchTo().window(mainWindowid);

		// 17. Print Browser window URL

		String browserwindowURL = driver.getCurrentUrl();
		System.out.println(browserwindowURL);

		// 18. get the size of window

		int height = driver.manage().window().getSize().getHeight();
		int width = driver.manage().window().getSize().getWidth();

		System.out.println(height + "x" + width);

		// 19. close the current window

		driver.close();
		// 20. close all remaining windows
		driver.quit();

	}

}
