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

public class TutorialsPointDemo_Page {

	WebDriver driver;
	
	// constructor Initialization
	
	public TutorialsPointDemo_Page(WebDriver driver)
	{
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	
	// element Initialization
	
	@FindBy(xpath="//*[@id='headingOne']/button")
	WebElement WebElementClick;
	
	@FindBy(xpath="//a[normalize-space()='Check Box']")
	WebElement checkBoxeLinkClick;
	
	@FindBy(xpath="//*[@id='bs_1']/span[1]")
	WebElement FirstPlus;
	
	@FindBy(xpath="//*[@id='bf_1']/span[1]")
	WebElement secondPlus;
	
	@FindBy(xpath="//*[@id='bf_2']/span[1]")
	WebElement thirdPlus;
	
	@FindBy(xpath="//div[@class='tree_main']//ul//li//ul//ul//input[@type='checkbox']")
	List<WebElement>checkBoxesDemo;
	
	@FindBy(xpath="//*[@id='navMenus']/li[3]/a")
	WebElement radioBtnLink;
	
	@FindBy(xpath="//div[@class='col-md-8 col-lg-8 col-xl-8']//input")
	List<WebElement>TotalRadBtns;
	
	@FindBy(xpath="//*[@id=\"navMenus\"]/li[4]/a")
	WebElement WebtableLinkDemo;
	
	@FindBy(xpath="//div[@class='bd-example table-responsive']//table//tbody//tr//td")
	List<WebElement>totalWebTable;
	
	@FindBy(xpath="//div[@class='bd-example table-responsive']//tbody//tr//td[4]")
	List<WebElement>specificColumnDataDemo;
	
	@FindBy(xpath="//div[@class='bd-example table-responsive']//tbody//tr[2]//td[5]")
	WebElement singleDataWebtable;
	
	@FindBy(xpath="//div[@class='bd-example table-responsive']//tbody//tr[2]//td")
	List<WebElement>secondRowData;
	
	@FindBy(xpath="//div[@class='bd-example table-responsive']//tbody//tr//td[5]")
	List<WebElement>sumData;
	
	
	
	@FindBy(xpath="//button[normalize-space()='Elements']")
	WebElement againClickOnElementsdrp;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
    @FindBy(xpath="//*[@id='headingTwo']/button")
	WebElement formLink;
	
	@FindBy(xpath="//*[@id=\"collapseTwo\"]/div/ul/li[2]/a")
	WebElement loginLink;
	
	@FindBy(xpath="//input[@id='email']")
	WebElement usrnameEnter;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement passEnter;
	
	@FindBy(xpath="//input[@class='btn btn-primary']")
	WebElement loginBtnClick;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FindBy(xpath="//button[normalize-space()='Alerts, Frames & Windows']")
	WebElement alertFrameWinClick;
	
	@FindBy(xpath="//a[@href='browser-windows.php']")
	WebElement clickBrowserWin;
	
	@FindBy(xpath="//button[text()='New Tab']")
	WebElement newTab;
	
	@FindBy(xpath="//*[@id=\"headingThree\"]/button")
	WebElement AlerFrDrpClick;
	
	@FindBy(xpath="//a[normalize-space()='Alerts']")
	WebElement alertClick;
	
	@FindBy(xpath="/html/body/main/div/div/div[2]/div[4]/button")
	WebElement clickPromtAlert;
	
	@FindBy(xpath="//*[@id=\"collapseThree\"]/div/ul/li[3]/a")
	WebElement clickFrame;
	
	@FindBy(xpath="/html/body/main/div/div/div[2]/iframe[1]")
	WebElement frame1Switch;
	
	@FindBy(xpath="//h1[text()='Selenium - Automation Practice Form']")
	WebElement textFrame1;
	
	
	
	
	
	
	
	
	
	
	
	@FindBy(xpath="//*[@id=\"headingFour\"]/button")
	WebElement widgetClick;
	
	@FindBy(xpath="//*[@id=\"collapseFour\"]/div/ul/li[3]/a")
	WebElement datePickerLinkClick;
	
	@FindBy(xpath="//input[@id='datetimepicker1']")
	WebElement datePickerTextBox;
	
	@FindBy(xpath="/html/body/div[2]/div[1]/div/div/select")
	WebElement monthDrp;
	
	@FindBy(xpath="/html/body/div[2]/div[1]/div/div/div/input")
	WebElement yearOptions;
	
	@FindBy(xpath="/html/body/div[2]/div[1]/div/div/div/span[2]")
	WebElement backDrpBtn;
	
	@FindBy(xpath="//div[@class='dayContainer']//span")
	List<WebElement>DatePckerDaySelect;
	
	@FindBy(xpath="//*[@id=\"collapseFour\"]/div/ul/li[4]/a")
	WebElement sliderLinkClick;
	
	@FindBy(xpath="//input[@id='ageInputId']")
	WebElement minSliderDemo;
	
	
	
	
	
	@FindBy(xpath="//button[normalize-space()='Widgets']")
	WebElement widgetLinkClickAgain;
	
	
	
	
	@FindBy(xpath="//*[@id='headingFive']/button")
	WebElement interactionLinkDemo;
	// we have scrolled the page after this to interact with the drag and drop in a selenium
	
	@FindBy(xpath="//*[@id='collapseFive']/div/ul/li[4]/a")
	WebElement drag;
	
	@FindBy(xpath="//a[normalize-space()='Dragabble']")
	WebElement drop;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// respective Action Method
	
	
	public void webElementLinkClick()
	{
		
		WebElementClick.click();
		
	}
	
	public void checkBoxLinkClick()
	{
		
		checkBoxeLinkClick.click();
	}
	
	public void firstPlusClick()
	{
		
		FirstPlus.click();
	}
	
	public void secondPlusClick()
	{
		secondPlus.click();
	}
	
	public void thirdPlusClick()
	
	{
		thirdPlus.click();
	}
	
	public void totalCheckBoxesCount()
	{
		
		int checkSize=checkBoxesDemo.size();
		
		System.out.println("total number of the checkBoxes on The Webtable are:"+checkSize);
	}
	
//	public void scrollThePage()
//	{
//		
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		
//		js.executeScript("arguments[0].scrollIntoView(true);", secondPlus);
//		
//	}
//	
//	public void selectSpecificCheckBox()
//	{
//		
//		for(int i=0;i<checkBoxesDemo.size();i++)
//		{
//			
//			checkBoxesDemo.get(i).click();
//		}
//	}
	
	public void radioBtnClick()
	{
		
		radioBtnLink.click();
	}
	
	public void radioBtbCounts()
	{
		int rads=TotalRadBtns.size();
		
		System.out.println("total numbers of the radio buttons on the webpage are:"+rads);
		
	}
	
	public void selectRadBtnDemo()
	{
		
		for(int i=0;i<TotalRadBtns.size()-2;i++)
		{
			TotalRadBtns.get(i).click();
		}
	}
	
	public void webTableLinkClick()
	{
		
		WebtableLinkDemo.click();
		
	}
	
	
	
	public void totalElementWebtableDemo()
	{
		
		int webTableSize=totalWebTable.size();
		
		System.out.println("total numbers of the webtable elements are:"+webTableSize);
		
		
		}
	
	
	public void SpecificColumnData()
	{
		
		for(WebElement c:specificColumnDataDemo)
		{
			
			String T=c.getText();
			System.out.println("total numbers of the text whicha are in the fitth column of the webtable are:"+T);
		}
		
		
	}
	
	public void singleDataWebtableDemo()
	{
		
		String data=singleDataWebtable.getText();
		
		System.out.println("the single data which are on the webtable is:"+data);
		
		
	}
	
	public void secondRowDataDemo()
	{
		for(WebElement r:secondRowData)
		{
			String R=r.getText();
			System.out.println("second row data which are on the webtable of the Webpage:"+R);
		}
		
	}
	
	public void sumCalFithColnDemo()
	{
		
		int colSum=sumData.size();
		System.out.println("size of the fifth column is:"+colSum);
		
	}
	
//	public void countAddAndAverage()
//	{
//		
//		
//			
//		}
		
	
	
	public void elementBtnClickAgain()
	{
		againClickOnElementsdrp.click();		
	}
	
	
	public void MinAndMaxSalaryDemo() {
	    int sum = 0;
	    int maxPrice = Integer.MIN_VALUE;
	    int minPrice = Integer.MAX_VALUE;

	    for (WebElement element : sumData) {
	        String value = element.getText().trim();
	        int price;
	        try {
	            price = Integer.parseInt(value);
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid number format for value: " + value);
	            continue; // Skip this iteration if parsing fails
	        }

	        sum += price;

	        if (price > maxPrice) {
	            maxPrice = price;
	        }
	        if (price < minPrice) {
	            minPrice = price;
	        }
	    }

	    System.out.println("Total sum of prices = " + sum);
	    float avg = (float) sum / sumData.size();
	    System.out.println("Average of prices = " + avg);
	    System.out.println("Maximum price = " + maxPrice);
	    System.out.println("Minimum price = " + minPrice);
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
    
    
    
    
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public void clickBrowserWinLink()
//	{
//		
//		clickBrowserWin.click();
//		
		
//	}
    
	
	public void loginClick()
	{
		loginLink.click();
		
	}
	
	public void enterUserDemo(String user)
	{
		usrnameEnter.sendKeys(user);
		
	}
	
	public void enterPassDemo(String pass)
	{
		passEnter.sendKeys(pass);
		
	}
	
	
	public void click()
	{
		loginBtnClick.click();
	}
//	public void newTabClick()
//	
//	{
//		newTab.click();		
//	}
//	
//	public void getWindowIds()
//	{
//		Set<String>winIds=driver.getWindowHandles();
//		
//		System.out.println("window ids are on the webtable");
//		
//		ArrayList<String> array=new ArrayList<>(winIds);
//		
//		String parentWin=array.get(0);
//		driver.switchTo().frame(parentWin);
//		
//		String Pid=driver.getWindowHandle();
//		System.out.println("parent window id is after switched into the another window");
//	}
//	
//	public void closeWin()
//	{
//		driver.close();
//		
//	}
	
	public void formLinkClick()
	{
		
		formLink.click();
		System.out.println("successfully has clicked on the form link");
		
	}
	
//	
	public void AlertFrameDrpClick()
	{
		
		AlerFrDrpClick.click();
		
	}
	
	public void clickOnAlertDemo()
	{
		
		alertClick.click();
	}
	
	public void clickOnPromptAlert()
	{
		clickPromtAlert.click();
		
	}
	
	public void alertHandlingDemo()
	{
		
		Alert myalert=driver.switchTo().alert();
		
		myalert.sendKeys("welcome to the prompt alert");
		
		driver.switchTo().alert().dismiss();
		
	}
	
	public void clickOnFrameLink()
	{
		
		clickFrame.click();
		
	}
	
	public void switchIntoFrame()
	{
		
		driver.switchTo().frame(frame1Switch);
	}
	
	public void frameTextGet()
	{
		
		boolean value=textFrame1.isDisplayed();
		
		if(textFrame1.isDisplayed())
		{
			System.out.println("text is visible on the Webpage");
			
		}
		else
		{
			System.out.println("text is not visible on the Webpage");
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void widgetLinkClick()
	{
		
		widgetClick.click();
	}
	
	public void datePickerDemo()
	{
		datePickerLinkClick.click();
	}
	
	public void datePickerTextBoxClick()
	{
		datePickerTextBox.click();
	}
	
	public void monthAndYearDrpSelect()
	{
		
		Select sl = new Select(monthDrp);
	    sl.selectByValue("2"); // Selecting February

	    String y = "2000";
	    String D = "13";

	    while (true)
	    {
	        String year = yearOptions.getText().trim(); 

	        if (year.equals(y))
	        {
	            break;
	        }

	        backDrpBtn.click(); 

	        try {
	            Thread.sleep(500); 
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }

	    // Select the day
	    for (WebElement d : DatePckerDaySelect)
	    {
	        if (d.getText().equals(D))
	        {
	            d.click();
	            break;
	        }
	    }
	}
	
	public void sliderLinkClickDemo()
	{
		
		sliderLinkClick.click();
	}
	
	
	
	public void sliderHandlingDemo()
	{
		
		Actions  act=new Actions(driver);
		act.dragAndDropBy(minSliderDemo, 100, 0).perform();
		
		System.out.println(minSliderDemo.getLocation());
	}
	
	
	
	public void widgetLinkAgain()
	{
		widgetLinkClickAgain.click();	
	
	
	}
	
	
	public void scrollThepageBottom()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		
	}
	
	public void interactionLinkClick()

	{
		interactionLinkDemo.click();
	}
	
	
	public void dragAndDrop()
	{
		Actions act=new Actions(driver);
		
		act.dragAndDrop(drop, formLink).perform();
		
		System.out.println("successfully has performed the drag and drop operation");
		
	}
	
	public void cookiesHandlingDemo(){
		
		Set<Cookie>cookies=driver.manage().getCookies();
		
		System.out.println("total cookies are available on the Webpage are:"+cookies.size());
		
		
		// to add the cookie 
		
		Cookie cobj=new Cookie("sach", "35");
		
		driver.manage().addCookie(cobj);
		
		// print the cookies after adding new one
		
		cookies=driver.manage().getCookies();
		System.out.println("total numbers of the cookies after adding a new one in that:"+cookies);
		
		
		// to print cookies name and its value
		
		for(Cookie c:cookies)
		{
			
			System.out.println(c.getName());
			
			System.out.println(c.getValue());
		}
		
		// to delete the perticular cookie from the webtable
		
		driver.manage().deleteCookie(cobj);
		System.out.println("total numbers of the cookies after deleting perticular one:"+cookies);
		
		
		// to delete all the cookies from the webtable and print after deleting all
		
		driver.manage().deleteAllCookies();
		
		cookies=driver.manage().getCookies();
		
		System.out.println("total numbers of the cookies after deleting the all:"+cookies);
		
	}
	
	
	
	
	
	
	
	
	
}
