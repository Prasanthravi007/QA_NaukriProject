package com.runner;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.base.Baseclass;
import com.listener.ExtentReport_Test;
import com.pageobjectmanager.PageObjectManager;

public class NaukriRunner extends Baseclass {

	@BeforeClass
	public void proprtySetup() {
		browserLaunch(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		launchingUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));

	}

	@Test
	public void NaukriLogin() throws IOException {
		ExtentReport_Test.extenttest = extentReports
				.createTest("Login Test" + " : " + Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Naukri Application Testing");
		Assert.assertTrue(
				PageObjectManager.getPageObjectManager().getNaukriLogin().validLogin(ExtentReport_Test.extenttest));
	}
	@AfterClass
	public void termination() {
		browserTerminate();
	}
	@BeforeSuite
	private void testStart() {
		extentReportStart(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("reportstart"));
	}
	@AfterSuite
	private void testEnd() throws IOException {
		extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("reportend"));
	}
	
}