package com.selenium.basics;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AssertConcepts {

	public static void main(String[] args) {
		
		//1. Hard Assertions = > will fail the test case immediatly => this is static method
		//2. Soft Assertions = > will record and fail the test case at the end = > this is non static method
		
		//#1
		Assert.assertEquals("Loki", "Loki");
		Assert.assertNotEquals("aadvi", "aadvika");
		Assert.assertTrue(5>4);
		Assert.assertFalse(4>5);
		Assert.assertNull(null);
		Assert.assertNotNull(123);
		//Assert.fail("Fail");

		
		SoftAssert softassert=new SoftAssert();
		
		softassert.assertEquals("Loki", "loki");
		softassert.assertNotEquals("aadvi", "advika");
		softassert.assertTrue(5>4);
		softassert.assertFalse(4<5);
		softassert.assertNull(123);
		softassert.assertNotNull(null);
		softassert.fail("Fail");
		softassert.assertAll();
		
		
		System.out.println("Excecution completed");
		
		
		
		
		
	}

}
