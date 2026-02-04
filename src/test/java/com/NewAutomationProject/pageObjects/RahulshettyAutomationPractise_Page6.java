package com.NewAutomationProject.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RahulshettyAutomationPractise_Page6 {
	
	WebDriver driver;
	
	public RahulshettyAutomationPractise_Page6(WebDriver driver)

	{
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
		
		
	}
	
	// webElement Initialization
	
	@FindBy(xpath="/html/body/h1")
	WebElement practiseText;
	
	@FindBy(xpath="//div[@id='radio-btn-example']//input[@class='radioButton']")
	List<WebElement>rads;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// respective actions method
	
	
	public void getText()
	{
		String text=practiseText.getText();
		System.out.println("title of the text is:"+text);
		
	}
	
	public void radBtns()
	{
		
		System.out.println("total numbers of the radio button on the webpage are:"+rads.size());
	}
	
	// to select the perticular radio button on the webpage are
	
	
	public void selectRadBtn()
	{
		
	for(int i=1;i<+rads.size();i++)
	{
		
		rads.get(i).click();
		
		System.out.println("successfully has selected the second radio button on the webpage");
	}
		
	}
	
	
	
	
	
	
	
	
	
	

}
