package com.framework.testng;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class AppTest extends AppCommons{

	@Test(groups= {"Sanity"})
	public void Testcase1() {

		//Assert.fail();
		System.out.println("Test case 1 is done");

	}
	@Test(groups= {"Unit"})
	public void Testcase2() {

		System.out.println("Test case 2 is done");

	}
	@Test(priority=-1, groups= {"Sanity","Unit"})
	public void Testcase3() {

		System.out.println("Test case 3 is done");

	}

}
