package com.NewAutomationProject.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnvatoLoginPage {
WebDriver driver;
	
	public EnvatoLoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	// initialize the webelement using @FindBy
	
	
	@FindBy(xpath="//*[@id='spec-user-username']")
	WebElement logInBtn;
	
	@FindBy(xpath="//input[@id='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath="//button[@class='sc-jgmqJh sc-cXrvCr sc-jUCZac fzsKuW cswOKS iXAUXz']")
	WebElement login;
	
	@FindBy(xpath="//a[normalize-space()='More']")
	WebElement moreBtnScroll;
	
	@FindBy(xpath="//input[@class='js-term search-field__input-field']")
	WebElement searchProductBox;
	
	@FindBy(xpath="//div[@class='search-field -border-light h-ml2']//i[@class='e-icon -icon-search']")
	WebElement clickBtn;
	
	@FindBy(xpath="//div[@class='search-item_cards_container_component__list']//div[1]//div[1]//div[1]//div[2]//h3[1]//a[1]")
	WebElement clickOnProductSearchLink;
	
	@FindBy(xpath="//*[@id=\"purchase-form\"]/form/div/div[1]/div[1]/div/b/span")
	WebElement productTextValue;
	
	
	
	// respective actions method
	
	public void loginBtnDemo()
	{
		
		logInBtn.click();
	}
	
	public void enterUsername(String user)
	{
		username.sendKeys(user);
		
	}
	
	public void enterPassword(String pass)
	{
		password.sendKeys(pass);
		
	}
	
	
	
	
	public void loginBtnClick()
	{
		login.click();
	}
	
	public void scrollPage()

	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].scrollIntoView(true);", moreBtnScroll);
		
	}
	public void productSearchBox(String item)
	{
//		searchProductBox.sendKeys(item);
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@class, 'js-term search-field__input-field')]")));
		    searchBox.sendKeys(item);
	}
	
	public void clickOnProSearchBtn()
	{
		clickBtn.click();
		
	}
	
	public void clickOnProductlink()
	{
		clickOnProductSearchLink.click();
	}
	
	public void productSearchTextDemo()
	{
	  String text=productTextValue.getText();
	  System.out.println("price of the product is:"+text);
	}
	
	
	
	}


