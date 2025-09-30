package com.selenium.basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentLocators {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 
		 driver.manage().window().maximize();
		 
		 driver.get("https://parabank.parasoft.com/parabank/index.htm");
		 
		 //Find all elements present in top bar
		 
		 driver.findElement(By.cssSelector("img[src='images/clear.gif']"));
		 
		 driver.findElement(By.className("Solutions"));
		 driver.findElement(By.cssSelector("ul[class='leftmenu'] li a[href='about.htm']"));
		 driver.findElement(By.linkText("ul[class='leftmenu'] li a[href='services.htm']"));
		 driver.findElement(By.linkText("ul[class='leftmenu'] li a[href='http://www.parasoft.com/jsp/products.jsp']"));
		 driver.findElement(By.linkText("ul[class='leftmenu'] li a[href='http://www.parasoft.com/jsp/pr/contacts.jsp']"));
		 driver.findElement(By.linkText("ul[class='leftmenu'] li a[href='admin.htm']"));
		 //Find all elements present in username and password
		 
		 driver.findElement(By.name("username"));
		 driver.findElement(By.name("password"));
		 driver.findElement(By.cssSelector("input[value='Log In']"));
		 driver.findElement(By.xpath("//p//a[@href='register.htm']"));
		 driver.findElement(By.xpath("//p//a[text()='Forgot login info?']"));
		 driver.findElement(By.xpath("//p//a[contains(text(),'Forgot login')]"));
		 driver.findElement(By.xpath("//p//a[contains(@href,'register')]"));
		 driver.findElement(By.xpath("//p//a[starts-with(@href,'register')]"));
		

	}

}
