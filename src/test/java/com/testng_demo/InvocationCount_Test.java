package com.testng_demo;

import org.testng.annotations.Test;

public class InvocationCount_Test {
	
	@Test(invocationCount = 50)
	private void demo() {
		System.out.println("OK Tested");
	}

}
