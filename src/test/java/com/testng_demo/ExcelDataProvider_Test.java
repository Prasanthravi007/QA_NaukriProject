package com.testng_demo;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.base.Baseclass;

public class ExcelDataProvider_Test extends Baseclass {
	
	@DataProvider(name = "orangeLogin")
	public Object[][] dataProvider(){
		String filePath =System.getProperty("user.dir")+"\\Excel data\\TestData.xlsx";
		String sheetName ="data";
		Object[][] excelData = ExcelReader.getExcelData(filePath, sheetName);
		return excelData;
	}
	@Test(dataProvider = "orangeLogin")
	private void orangeLogin(String username,String password) {
		browserLaunch("chrome");
		launchingUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		staticWait(2000);
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

}
