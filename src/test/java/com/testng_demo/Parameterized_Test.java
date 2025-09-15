package com.testng_demo;

import org.openqa.selenium.By;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.base.Baseclass;

public class Parameterized_Test extends Baseclass {
	@Test
	@Parameters({"username","password"})
	private void orangeLogin(String username,String password) {
		browserLaunch("chrome");
		launchingUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		staticWait(2000);
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
	}

}
