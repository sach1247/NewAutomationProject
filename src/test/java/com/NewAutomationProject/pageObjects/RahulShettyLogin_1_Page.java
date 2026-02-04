package com.NewAutomationProject.pageObjects;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class RahulShettyLogin_1_Page {

	WebDriver driver;
	
	public RahulShettyLogin_1_Page(WebDriver driver)
	
	{
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	// webElement initialization
	
	@FindBy(xpath="//button[text()='Home']")
	WebElement homeBtnEnaCheck;
	
	@FindBy(xpath="//img[@class='logoClass']")
	WebElement logo;
	
	
	@FindBy(xpath="//div[@id='radio-btn-example']//label//input[@name='radioButton']")
	List<WebElement>rad;
	
	@FindBy(xpath="//select[@id='dropdown-class-example']")
	WebElement drp;
	
	@FindBy(xpath="//div[@id='checkbox-example']//label//input[@type='checkbox']")
    List<WebElement>checkBoxes;	
	
	@FindBy(xpath="//input[@id='alertbtn']")
	WebElement alert;
	
	@FindBy(xpath="//a[text()='Open Tab']")
	WebElement tab;
	
	@FindBy(xpath="//button[text()='Open Window']")
	WebElement clickNewWindow;
	
	@FindBy(xpath="//legend[text()='Web Table Example']")
	WebElement scrollTextForWebTable;
	
	@FindBy(xpath="//table[@id='product']//tbody//tr//td")
	List<WebElement>webtableHandling;
	
	@FindBy(xpath="//legend[text()='Mouse Hover Example']")
	WebElement scrollMouseHover;
	
	@FindBy(xpath="//button[text()='Mouse Hover']")
	WebElement mouseHover;
	
	@FindBy(xpath="//a[text()='Reload']")
	WebElement reload;
	
	@FindBy(xpath="//iframe[@id='courses-iframe']")
	WebElement coursesIframe;
	
	@FindBy(xpath="/html/body/div/header/div[3]/div/div/div[2]/nav/div[2]/ul/li[2]/a")
	WebElement coursesLinkClick;
	
	@FindBy(xpath="//table[@id='product']//tbody//tr//td[3]")
	List<WebElement>thirdColumn;
	
	
	
	// respective actions method
	
	
	public void clickOnHomeBtn()
	{
		
		boolean value=homeBtnEnaCheck.isEnabled();
		
		if(homeBtnEnaCheck.isEnabled())
		{
			System.out.println("button is enabled");
		}
		else
		{
			System.out.println("button is not selected");
		}
	}
	
	public void logoCheckDemo()
	{
		String Mlogo=logo.getText();
		System.out.println("logo on the main page is:"+Mlogo);
		
	}
	
	public void radioBtnHandling()
	{
		
		int rads=rad.size();
		System.out.println("total numbers of the radio button are:"+rads);
		
		
	for(int i=2;i<rad.size();i++)
	{
		
		rad.get(i).click();
		System.out.println("successfully has selected the last radio btn");
		
	}
	
	
	
		
		
	}
	
	public void drpHandDemO()
	{
		
		Select sl=new Select(drp);
        sl.selectByIndex(0);
		
	}
	
	public void checkBoxHanDemo()
	{
		
		int chck=checkBoxes.size();
		System.out.println("total nummbers of the checkbox on the webpage are:"+chck);
		
		//select the last two checkbox 
		
		for(int i=0;i<checkBoxes.size();i++)
		{
			
			checkBoxes.get(i).click();
		}
	}
	
	public void HandlingAlert() throws InterruptedException
	{
		
		alert.click();
		
		Alert myalert=driver.switchTo().alert();
		System.out.println("text on the alert is:"+myalert.getText());
		
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
	}
	
	public void tabHandlingDemo() throws InterruptedException
	{
		
		tab.click();
		
		Thread.sleep(3000);
		
		driver.close();
		
		System.out.println("successfully has closed the page ");
		
	}
	
	public void clickOnWindow()
	{
		
		clickNewWindow.click();
		
	}
	
	public void closeCurrWind() throws InterruptedException
	{
		Set<String> allWindows = driver.getWindowHandles();

	    // Convert Set to List to access by index
	    List<String> windowList = new ArrayList<>(allWindows);

	    String secWin=windowList.get(1);
	    driver.switchTo().window(secWin);
	    
	    Thread.sleep(3000);
	    driver.close();
		
		
		
	}
	
	public void scrollForWebTableDemo()
	{
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollTextForWebTable);
		
		
		
		
	}
	
	public void WebTableHandlingDemo()
	{
		
		int actualEleCount=webtableHandling.size();
//		Assert.assertEquals(webtableHandling, 33, "Row count mismatch");
//		System.out.println("Web table element count verified");
		
		System.out.println("size of an element which are on the webtable:"+actualEleCount);
		
		
		
		
	for(WebElement w:webtableHandling)
	{
		String web = w.getText().trim();

	    Assert.assertFalse(web.isEmpty(), "Text is empty for one of the web elements");
	    System.out.println("Web element text:"+web);
	}
	
		
	}
	
	public void scrollMouseDemo()
	{
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollMouseHover);
		
		Assert.assertTrue(scrollMouseHover.isDisplayed(), "Element is not visible after scrolling.");

		
	}
	
	public void MouseHoverDemo()
	{
		
		Actions act=new Actions(driver);
		
		act.moveToElement(mouseHover).moveToElement(reload).click().perform();
		
	}
	
	public void FrameHandlingDemo()
	{
		
		driver.switchTo().frame(coursesIframe);
		//Assert.assertTrue(coursesIframe.isDisplayed(), "Iframe is not visible.");

		
	}
	
	public void clickCourseLin()
	{
		coursesLinkClick.click();
		
	}
	
	public void cookiesHandlingDemo()
	{
		Set<Cookie>cookies=driver.manage().getCookies();
		System.out.println("total numbers of the cookies on the webpage are:"+cookies.size());
		
		
		for(Cookie e:cookies)
		{
			System.out.println(e.getName()+" "+e.getValue());
			
		}
	}
	
	public void checkBrokenLinks() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    List<WebElement> links = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.tagName("a")));

	    if (links.isEmpty()) {
	        System.out.println("⚠️ No links found on the page!");
	        return;
	    }

	    System.out.println("Total Links Found: " + links.size());

	    for (int i = 0; i < links.size(); i++) {
	        try {
	            links = driver.findElements(By.tagName("a")); // ✅ Refresh list
	            WebElement link = links.get(i);

	            String url = link.getAttribute("href");

	            if (url != null && !url.isEmpty()) {
	                verifyLink(url);
	            } else {
	                System.out.println("⚠️ Skipping empty or null link");
	            }
	        } catch (StaleElementReferenceException e) {
	            System.out.println("🔄 Stale Element Found, Retrying...");
	            i--; // ✅ Retry the same index
	        } catch (IndexOutOfBoundsException e) {
	            System.out.println("❌ Index Out of Bounds: Skipping invalid index");
	        }
	    }
	}
    // Method to verify if a link is broken
    public void verifyLink(String linkUrl) {
        try {
            URL url = new URL(linkUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD");
            connection.connect();

            int responseCode = connection.getResponseCode();

            if (responseCode >= 400) {
                System.out.println("❌ Broken Link: " + linkUrl + " - Response Code: " + responseCode);
            } else {
                System.out.println("✅ Valid Link: " + linkUrl + " - Response Code: " + responseCode);
            }
        } catch (IOException e) {
            System.out.println("⚠️ Exception Checking URL: " + linkUrl + " - " + e.getMessage());
        }
    }
    

    
    public void webtableValueBelongsTo()
	{
		
		
		for (WebElement row : thirdColumn) {
            List<WebElement> cols = row.findElements(By.tagName("td"));

            if (cols.size() > 2) { 
                String thirdColumnValue = cols.get(2).getText();

                if (thirdColumnValue.equals("25")) {
                    String firstColumn = cols.get(0).getText();
                    String secondColumn = cols.get(1).getText();
                    System.out.println(firstColumn + " - " + secondColumn);
                }
            }
    
    
	
	
	
	
	
	
	
	
	
	
	
		}
		
		
	}
    public void averageCountFromThirdColumn()
    {
    	int sum=0;
   	 
    	int count = thirdColumn.size(); 

         
    	
    	 for (WebElement priceElement : thirdColumn) {
             int price = Integer.parseInt(priceElement.getText().trim());
             sum += price;
         }
    	 
    	// Calculate average
         double average = (double) sum / count;

         // Print results
         System.out.println("Total Sum: " + sum);
         System.out.println("Average Price: " + average);
    	
    	
    }
}
	
	

		
	
