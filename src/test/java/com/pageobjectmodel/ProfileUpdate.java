package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.base.Baseclass;
import com.interfaceelements.ProfileUpdateInterfaceElements;

public class ProfileUpdate extends Baseclass implements ProfileUpdateInterfaceElements{
	
	
	@FindBy(xpath = menu_xpath)
	private WebElement menu;
	@FindBy(linkText = viewProfile_linkText)
	private WebElement viewProfile;
	@FindBy(xpath = edit_xpath)
	private WebElement edit;
	@FindBy(xpath = workStatus_xpath)
	private WebElement workStatus;
	@FindBy(xpath = selectYear_xpath)
	private WebElement year;
	
	

}
