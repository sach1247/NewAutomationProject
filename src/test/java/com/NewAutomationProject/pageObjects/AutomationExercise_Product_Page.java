package com.NewAutomationProject.pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutomationExercise_Product_Page {
	WebDriver driver;
	
	public AutomationExercise_Product_Page(WebDriver driver)
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	
	// WebElement Initialization
	
	
	@FindBy(xpath="//a[text()=' Products']")
	WebElement producutLinkClick;
	
	@FindBy(xpath="//h2[text()='All Products']")
	WebElement allProductTextUptpScroll;
	
	@FindBy(xpath="/html/body/section[2]/div/div/div[2]/div/div[3]/div/div[2]/ul/li/a")
	WebElement addtoCartProduct;
	
	@FindBy(xpath="//span[text()='Rs. 400']")
	WebElement priceText;
	
	@FindBy(xpath="//button[@class='btn btn-default cart']")
	WebElement addproduct;
	
	@FindBy(xpath="//u[text()='View Cart']")
	WebElement viewCart_PopupLink;
	
	@FindBy(xpath="//a[text()='Proceed To Checkout']")
	WebElement proceedToCheckoutLink;
	
	@FindBy(xpath="//b[text()='Total Amount']")
	WebElement scrollUptoTotalAmountText;
	
	@FindBy(xpath="//textarea[@name='message']")
	WebElement messageEnterBox;
	
	@FindBy(xpath="//a[text()='Place Order']")
	WebElement placeOrderFun;
	
	// respective action method
	
	
	public void productLinkClick()
	{
		producutLinkClick.click();
		
	}
	
	public void allProductTextUptpScroll()

	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);", allProductTextUptpScroll);
		
	}
	
	public void addtoCartProductClick()
	{
		
		addtoCartProduct.click();
		
	}
	
	public void getText()
	{
		String price=priceText.getText();
		System.out.println("text of the product price is:"+price);
		
	}
	
	public void addProductIntoCartFun()
	{
		addproduct.click();
		
	}
	
	public void viewCartLink()
	{
		
		viewCart_PopupLink.click();
	}
	
	public void proceedChecoutLink()
	{
		proceedToCheckoutLink.click();
	}
	
	public void scrollUptoTotalAmount()
	{
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollUptoTotalAmountText );
}
	
	
	public void messageEnterDemo()
	{
		
		messageEnterBox.sendKeys("other colour of shirt would not be acceptable");
		
	}
	
	public void placeOrderFun()
	{
		placeOrderFun.click();
		
	}
	
	

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	

}
