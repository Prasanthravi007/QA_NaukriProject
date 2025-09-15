package com.testng_demo;

import org.testng.annotations.Test;

public class DependsOnMethod_Test {
	
	@Test
	private void sampleOne() {
		int x=22;
		System.out.println(x);
		System.out.println("Sample one");
	}
	@Test
	private void sampleTwo() {
		System.out.println("Sample two");
	}
	@Test(dependsOnMethods = "sampleOne")
	private void sampleThree() {
		System.out.println("Sample three");
	}
	

}
