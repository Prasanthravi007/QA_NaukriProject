package com.listener;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.base.Baseclass;

public class ExtentReport_Test {
	
	public static ExtentTest extenttest;
	
	@BeforeSuite
	public void extentTestReportStartup()throws IOException {
		Baseclass base = new Baseclass() {
		};
		base.extentReportStart(null);
	}
	@AfterSuite
	public void extentReportEnd() throws IOException {
		Baseclass base = new Baseclass() {
		};
		base.extentReportTearDown(null);	
	}

}
