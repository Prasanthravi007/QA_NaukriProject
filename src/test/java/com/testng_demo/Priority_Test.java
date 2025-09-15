package com.testng_demo;

import org.testng.annotations.Test;

public class Priority_Test {
	@Test(priority = -2)
	private void login() {
		System.out.println("LOGIN");
	}
	@Test(priority = -1)
	private void launchUrl() {
		System.out.println("Url launch");
	}
	@Test(priority = 0)
	private void usernama() {
		System.out.println("Enter Username");
	}
	@Test(priority = 5)
	private void password() {
		System.out.println("Enter Password");
	}

}
