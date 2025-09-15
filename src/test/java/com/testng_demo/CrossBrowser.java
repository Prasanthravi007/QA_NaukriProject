package com.testng_demo;

import org.testng.annotations.Test;

import com.base.Baseclass;

public class CrossBrowser extends Baseclass{
	@Test
	public void chrome() {
		browserLaunch("chrome");
		launchingUrl("https://www.primevideo.com/");
		System.out.println("Browser ID is: "+Thread.currentThread());
	}
	@Test
	public void edge() {
		browserLaunch("edge");
		launchingUrl("https://www.primevideo.com/");
		System.out.println("Browser ID is: "+Thread.currentThread());
	}
	@Test
	public void firefox() {
		browserLaunch("firefox");
		launchingUrl("https://www.primevideo.com/");
		System.out.println("Browser ID is: "+Thread.currentThread());
	}


}
