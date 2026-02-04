package com.NewAutomationProject.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PracctiseTestAutomationFor_Data_Driven_Testing_Demo {
	
	WebDriver driver;
	public PracctiseTestAutomationFor_Data_Driven_Testing_Demo(WebDriver driver)
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	
	
	// webElement Initialization
	
	@FindBy(xpath="//input[@id='username']")
	WebElement user;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement pass;
	
	@FindBy(xpath="//button[text()='Submit']")
	WebElement submitClickDemo;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// respective action method
	
	public void usernameEnterDemo(String username)
	{
		user.sendKeys(username);
		
	}
	
	public void passwordEnterDemo(String password)
	{
		pass.sendKeys(password);
		
	}
	
	public void clickLoginBtn()
	{
		
		submitClickDemo.clear();
	}
	
	
	

}
