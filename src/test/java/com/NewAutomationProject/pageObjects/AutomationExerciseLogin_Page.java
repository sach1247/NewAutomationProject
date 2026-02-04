package com.NewAutomationProject.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutomationExerciseLogin_Page {
	
	WebDriver driver;
	
	public AutomationExerciseLogin_Page(WebDriver driver)
	{
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	// WebElement Initialization
	
	
	
	@FindBy(xpath="//a[text()=' Signup / Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//div[@class='login-form']//input[@name='email']")
	WebElement emailField;
	
	@FindBy(xpath="//div[@class='login-form']//input[@name='password']")
	WebElement passField;
	
	@FindBy(xpath="//div[@class='login-form']//button[text()='Login']")
	WebElement loginBtnclick;

	
	
	// respective action method
	
	
	public void loginBtnclickDemo()
	{
		loginBtn.click();
		
	}
	
	
	public void emailEnterDemo(String email)
	{
	 
		emailField.sendKeys(email);
		
	}
	
	public void passEnterDemo(String pass)
	{
		
		passField.sendKeys(pass);
		
	}
	
	public void loginClickDemo()
	{
		loginBtnclick.click();
		
	}
	
	
	
	
	
	
	
	
	
}
