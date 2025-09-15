package com.testng_demo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SimpleAnnotations {
	
	@BeforeSuite
	public void propertySet() {
		System.out.println("Property Setting");
	}
	@BeforeTest
	public void browserLaunch() {
		System.out.println("Launching Browser");
	}
	@BeforeClass
	public void urlLaunch() {
		System.out.println("Launching the url");
	}
	@BeforeMethod
	public void login() {
		System.out.println("Login");
	}
	@Test
	public void mobiles() {
		System.out.println("mobiles");
	}
	@Test
	public void laptops() {
		System.out.println("laptops");
	}
	@Test
	public void airpods() {
		System.out.println("airpods");
	}
	@AfterMethod
	public void logout() {
		System.out.println("Logout");
	}
	@AfterClass
	public void screenshot() {
		System.out.println("screenshot");
	}
	@AfterTest
	public void close() {
		System.out.println("close");
	}
	@AfterSuite
	public void terminate() {
		System.out.println("terminate");
	}
	
	

}
