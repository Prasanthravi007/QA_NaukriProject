package com.testng_demo;

import org.testng.annotations.Test;

public class Grouping_Test {
	@Test(groups = "IOS")
	private void iphone13() {
		System.out.println("IPHONE 13");
	}
	@Test(groups = "IOS")
	private void iphone14() {
		System.out.println("IPHONE 14");
	}
	@Test(groups = "IOS") 
	private void iphone15() {
		System.out.println("IPHONE 15");
	}
	@Test(groups = "IOS")
	private void iphone16() {
		System.out.println("IPHONE 16");
	}
	
	@Test(groups = "Android")
	private void galaxy22() {
		System.out.println("Samsung galaxy S22");
	}
	@Test(groups = "Android")
	private void galaxy23() {
		System.out.println("Samsung galaxy S23");
	}
	@Test(groups = "Android")
	private void galaxy24() {
		System.out.println("Samsung galaxy S24");
	}
	@Test(groups = "IOS")
	private void macbook() {
		System.out.println("IOS");
	}
	
}
