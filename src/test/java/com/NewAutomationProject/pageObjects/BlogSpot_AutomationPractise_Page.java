package com.NewAutomationProject.pageObjects;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class BlogSpot_AutomationPractise_Page {
	WebDriver driver;
	
	
	// Constructor
	public BlogSpot_AutomationPractise_Page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//WebELement Initialization
	
	@FindBy(xpath="//input[@id='name']")
	WebElement nameField;
	
	@FindBy(xpath="//input[@id='email']")
	WebElement emailField;
	
	@FindBy(xpath="//input[@id='phone']")
	WebElement phoneField;
	
	@FindBy(xpath="//textarea[@id='textarea']")
	WebElement textAreaField;
	
	//radio button selection
	
	@FindBy(xpath="//div[@class='form-group']//div//input[@type='radio']")
	List<WebElement>radioBtns;
	
	//scrolling upto gender text
	@FindBy(xpath="//label[text()='Gender:']")
	WebElement scrollPageGenderText;
	
	// checkbox handling
	
	@FindBy(xpath="//div[@class='form-group']//input[@type='checkbox']")
	List<WebElement>checkBoxesHandling;
	
	//DropDown handling
	
	@FindBy(xpath="//select[@id='country']")
	WebElement Country;
	
	@FindBy(xpath="//label[text()='Sorted List:']")
	WebElement scrollSortedList;
	
	// Datipicker handling demo
	
	@FindBy(xpath="//input[@id='datepicker']")
	WebElement datePickerClick;
	
	@FindBy(xpath="//span[@class='ui-datepicker-year']")
	WebElement yearsDemo;
	
	@FindBy(xpath="//span[@class='ui-datepicker-month']")
	WebElement monthsDemo;
	
	@FindBy(xpath="//span[text()='Prev']")
	WebElement prevBtnClick;
	
	@FindBy(xpath="//table[@class='ui-datepicker-calendar']//tr//td")
	List<WebElement> allDates;
	
	// Datepicker  second handling
	
	@FindBy(xpath="//input[@id='txtDate']")
	WebElement DatepickerSecond;
	
	@FindBy(xpath="//select[@class='ui-datepicker-year']")
	WebElement yearDrp;
	
	@FindBy(xpath="//select[@class='ui-datepicker-month']")
	WebElement monthDrp;
	
	@FindBy(xpath="//table[@class='ui-datepicker-calendar']//tbody//tr//td")
	List<WebElement> dts;
	
	//tabs
	@FindBy(xpath="//input[@id='Wikipedia1_wikipedia-search-input']")
	WebElement tabs;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement sumbitBtn;
	
	@FindBy(xpath="//a[text()='Google Search']")
	WebElement googleSerClick;
	
	@FindBy(xpath="//button[@class='start']")
	WebElement startBtn;
	
	@FindBy(xpath="//button[@class='stop']")
	WebElement stopBtn;
	
	// confirmation alert
	@FindBy(xpath="//button[text()='Confirmation Alert']")
	WebElement confAlertDemo;
	
	//new tab click
	
	@FindBy(xpath="//button[text()='New Tab']")
	WebElement clickNewTab;
	
	//new window popups
	@FindBy(xpath="//button[text()='Popup Windows']")
	WebElement newWindowPopsClick;
	
	//scroll for moouse hover
	
	@FindBy(xpath="//h2[text()='Mouse Hover']")
	WebElement scrollForMouseHover;
		
	// Mouse Hover operation
	@FindBy(xpath="//button[text()='Point Me']")
	WebElement pointMeText;
	
	@FindBy(xpath="//a[text()='Laptops']")
	WebElement laptopText;
	
	@FindBy(xpath="//button[text()='Copy Text']")
	WebElement doubleClick;
	
	// Drag and Drop Operation
	@FindBy(xpath="//p[text()='Drag me to my target']")
	WebElement DragSourceEle;
	
	@FindBy(xpath="//div[@id='droppable']")
	WebElement dropDestEle;
	
	// Slider Handling
	@FindBy(xpath="//*[@id=\"slider-range\"]/span[1]")
	WebElement SliderPosXaxis;
	
	@FindBy(xpath="//*[@id=\"slider-range\"]/span[2]")
	WebElement SliderNegXaxis;
	
	//upload the single file
	
	@FindBy(xpath="//input[@id='singleFileInput']")
	WebElement singleFileUpload;
	
	// to upload multiplefiles
	
	@FindBy(xpath="//input[@id='multipleFilesInput']")
	WebElement MultipleFilesUploads;
	
	// ALL Anchor tag a
	 @FindBy(tagName = "a")
	 List<WebElement>allLinks;
	 
	 // static web_table handling
	 
	 @FindBy(xpath="//table[@name='BookTable']//tbody//tr//td")
	 List<WebElement>StatictableEle;
	 
	 @FindBy(xpath="//table[@name='BookTable']//tbody//tr//td[4]")
	 List<WebElement>thirdColumnData;
	 
	 // Dynamic webtable handling
	 
	 @FindBy(xpath="//table[@id='taskTable']//tbody//tr//td")
	 List<WebElement>dynWebtable;
	 
	  @FindBy(xpath="//table/tbody/tr")
	  List<WebElement> rows;
		     
	 
	 
	 
	 
	 
	
	
	// respective action method of the webElement
	
	public void nameField(String name)
	{
		
		nameField.sendKeys(name);
		System.out.println("successfully has entered the name");
	}
	
	public void emailField(String email)
	{
		
		emailField.sendKeys(email);
		System.out.println("successfully has entered the email");
	}
	
	public void phoneField(String phone)
	{
		phoneField.sendKeys(phone);
		
	}
	
	public void textAreaAdd(String add)
	{
		textAreaField.sendKeys(add);
		
	}
	
	// radio button handling 
	
	public void raionBtnDemo()
	{
		
		int radBtns=radioBtns.size();
		System.out.println("total numbers of the radion buttons on the webpage are:"+radBtns);
	}

	// select radion btn male/female
	
	public void selectRadBtnOptSel()
	{
		
		for(int i=1;i<=radioBtns.size();i++)
		{
		
			radioBtns.get(i).click();
			System.out.println("successfully has selected the female radio button");
			
		}
	}
	
	public void scrollPage()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollPageGenderText);
		
		Assert.assertTrue(true);
	}
	
	public void checkboxesCountDemo()
	{
		int checkBoxes=checkBoxesHandling.size();
		System.out.println("total numbers of the checkBoxes are on the webpage:"+checkBoxes);
	}
	
	
	// to select the first two checkbox
	public void selectCheckBox()
	{
		for(int i=0;i<checkBoxesHandling.size()-4;i++)
		{
			checkBoxesHandling.get(i).click();
			
			System.out.println("successfully has selected the first two checkboxes on the webpage");
		}
		
	}
	
	// dropdown hanling
	
	public void dropDwonHandDemo()
	{
		
		Select sl=new Select(Country);
		
		sl.selectByVisibleText("Australia");
		
		System.out.println("selected the dropdown opion using visible text method");
	}
	
	public void scrollBeforeDatePicker() {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", scrollSortedList);
	}

	
	public void datepickerClickDemo() throws InterruptedException
	{
		datePickerClick.click();
		System.out.println("successfully clicked on the datepicker");
		
		
		String year="2000";
		String month="April";
		String date="27";
		
		while(true)
		{
			String yrs=yearsDemo.getText();
			String mts=monthsDemo.getText();
			
			if(yrs.equals(year) && mts.equals(month)){
				
				break;
			
			
		}
			
			
			prevBtnClick.click();
			
			
		
	}
		
		int dtSize=allDates.size();
		System.out.println("size of the dates are:"+dtSize);
		
		
		for(WebElement dts:allDates)
		{
			String dates=dts.getText();
			
			if(dates.equals(date))
			{
				Thread.sleep(3000);
				dts.click();
			}
		}
		
	}
	
	public void secondDatepickerHandlingDemo() throws InterruptedException
	{
		
		DatepickerSecond.click();
		System.out.println("successfully has clicked on the second datepicker which is on the webpage");
		
		// handle month and year using the select class
		
		
		// select year
		Select sl=new Select(yearDrp);
		
		sl.selectByValue("2021");
		
		//select the month
		
		Select sl2=new Select(monthDrp);
		sl2.selectByValue("3");
		
		// to select the date from the datepicker
		
		String dt="27";
		
				
		int dates=dts.size();
		System.out.println("total numbers of the dates are available on the webpage are:"+dates);
		
		
		for(WebElement dt1:dts)
		{
			if(dt1.getText().equals(dt))
			{
				
				Thread.sleep(3000);
				dt1.click();
			}
		}
		
	}
	
	public void tabsHandlingDemo() throws InterruptedException
	{
		
		tabs.sendKeys("Google");
		sumbitBtn.click();
		googleSerClick.click();
		
		Thread.sleep(3000);
		
		driver.close();
		System.out.println("successfully has close the tab which is opend");
		
		String parentWindow=driver.getWindowHandle();
		tabs.click();
		
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
		    if (!window.equals(parentWindow)) {
		        driver.switchTo().window(window); // switch to child tab
		        
		        
		    }
		}
		googleSerClick.click();
		driver.switchTo().window(parentWindow);
	}
	
	public void dynamicBtnHandlingDemo()
	{
		
		if(startBtn.getText().equalsIgnoreCase("START"))
		{
			startBtn.click();
		}
		 
		if(stopBtn.getText().equalsIgnoreCase("STOP"))
		{
			stopBtn.click();
		}
	}
	
	
	public void AlertConfDemo() throws InterruptedException
	{
		confAlertDemo.click();
		
		Alert myalert=driver.switchTo().alert();
		//myalert.sendKeys("WELCOME TO THE CONFIRMATION ALERT");
		
		//To close the confirmation alert by clicking on the ok and cancel  button respectively
		
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		//driver.switchTo().alert().dismiss();
		
	
	
}
	
	public void tabClickAndGetTitleUrl()
	{
		clickNewTab.click();
		System.out.println("successfully has clicked on the new tab link on the webpage");
		
		System.out.println("title of the new opened tab is:"+driver.getTitle());
		System.out.println("current url of the new tab open page is:"+driver.getCurrentUrl());
		
		
	}
	
	public void newWindowPopupsDemo()
	{
		String parent = driver.getWindowHandle();
		newWindowPopsClick.click();
		

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
        if (!win.equals(parent)) {
        driver.switchTo().window(win);
        
        System.out.println("title of the new opened popus of the new window:"+driver.getTitle());
    }
}
	}
	
	public void scrollMouseHover()
	{
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].scrollIntoView(true);", scrollForMouseHover);
	}
	
	public void MouseHoverDemo()
	{
		
		Actions act = new Actions(driver);
		act.moveToElement(pointMeText).moveToElement(laptopText).click().perform();
		System.out.println("successfully has handled the mover operation");
	}
	
	public void doubleClickDemo()
	{
		
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).click().perform();
		
		System.out.println("successfully has clicked on the double click");
	}
	
	public void DragAndDropEle()
	{
		
		Actions act = new Actions(driver);
		act.dragAndDrop(DragSourceEle, dropDestEle).perform();
	}
	
	public void sliderHandlingDemo() throws InterruptedException
	{
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		act.dragAndDropBy(SliderPosXaxis, 50, 0).perform();                             //C:\Users\a2z\Music
		
		Thread.sleep(3000);
		act.dragAndDropBy(SliderNegXaxis, -30, 0).perform();
		
		
	}
	
	public void uploadSingleFileDemo()
	{
		singleFileUpload.sendKeys("C:\\Users\\a2z\\Music\\SHELKE_SACHIN_RESUME.pdf");
		
	}
	
	public void multipleFileUploadDemo()
	{
		
		String file1="C:\\Users\\a2z\\Music\\SHELKE_SACHIN_RESUME.pdf";
		
		String file2="C:\\Users\\a2z\\Music\\Sachin_Shelke_u_CV.pdf";
		
		MultipleFilesUploads.sendKeys(file1 + "\n" + file2);
	}
	
	public int getLinksCount() {
        return allLinks.size();
    }

    public void printAllLinks() {
        for (WebElement link : allLinks) {
         System.out.println(link.getText() + " --> " + link.getAttribute("href"));
        }
    }
    
    public int getBrokenLinksCount() {

        int brokenCount = 0;

        for (WebElement link : allLinks) {

            String url = link.getAttribute("href");

            if (url == null || url.isEmpty() || url.startsWith("javascript")) {
                continue;
            }

            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setConnectTimeout(5000);
                conn.connect();

                if (conn.getResponseCode() >= 400) {
                    System.out.println("BROKEN: " + url);
                    brokenCount++;
                }

            } catch (Exception e) {
                System.out.println("ERROR: " + url);
                brokenCount++;
            }
        }
        return brokenCount;
    }
    
    public void staticEleCountDemo()
    {
    	
    	int webtelements=StatictableEle.size();
    	System.out.println("total numbers of the element on the webpage are:"+webtelements);
    	
    	// print all the webtable element which are on the wetable
    	for(WebElement ele:StatictableEle)
    	{
    		String eles=ele.getText();
    		
    		System.out.println("elements are on the webtable:"+eles);
    		
    	}
    	
    }
    
    public void getThirdCulnDataStaticTable()
    {
    	
    	int thirdColnEleCount=thirdColumnData.size();
    	System.out.println("total numbers of the elemnts in the third column are:"+thirdColnEleCount);
    	
    	for(WebElement ele:thirdColumnData)
    	{
    		
    		String thirdColnText=ele.getText();
    		System.out.println("text of the third column are:"+thirdColnText);
    	}
    }
    
    public void CookiesHandling()
    {
    	
    	Set<Cookie>cookies=driver.manage().getCookies();
		System.out.println("cookies on the webpage are:"+cookies.size());
		
		
		for(Cookie cookie:cookies)
		{
			
			System.out.println(cookie.getName()+" "+cookie.getValue());
		}
		
		
		// to add the new cookie
		
		Cookie Cobj = new Cookie("sachshel","474");
		
		// get all the cookies after adding new one
		
		cookies=driver.manage().getCookies();
		System.out.println("cookies after adding new one are:"+cookies.size());
		
		
		// to delete the perticular cookies 
		
		driver.manage().deleteCookie(Cobj);
		
		// print the cookies after deleting new one which we had created
		
		cookies=driver.manage().getCookies();
		System.out.println("print the cookies after deleting new one:"+cookies.size());
		
		// delete all the cookies and print them all 
		
		driver.manage().deleteAllCookies();
		
		System.out.println("print the cookies after deleting all that:"+cookies.size());
		
		}
    
       public void dyanmicWebtableHandlingDemo()
       {
    	   
    	   int eleSize=dynWebtable.size();
    	   System.out.println("size of the the element on the dynamic webtable");
    	   
    	  for(WebElement ele:dynWebtable) 
    	  {
    		  
    		  String dynEle=ele.getText();
    		  System.out.println("element are on the dyanamic webtable:"+dynEle);
    	  }
    	   
    	  
    	  
    	  
       }
       
       public void highestCpuUsageDynWebtable() {

    	    double maxCpu = 0.0;
    	    String process = "";

    	    // Step 1: Get all rows ONCE
    	    List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

    	    // Step 2: Loop using WebElement (NOT index)
    	    for (WebElement row : rows) {

    	        // Step 3: Get CPU text and clean it (%, Mbps, etc.)
    	        String cpuText = row.findElement(By.xpath("./td[4]"))
    	                            .getText()
    	                            .replaceAll("[^0-9.]", "");

    	        // Step 4: Skip empty values
    	        if (cpuText.isEmpty()) {
    	            continue;
    	        }

    	        double cpu = Double.parseDouble(cpuText);

    	        // Step 5: Compare and store max value
    	        if (cpu > maxCpu) {
    	            maxCpu = cpu;
    	            process = row.findElement(By.xpath("./td[1]")).getText();
    	        }
    	    }

    	    System.out.println("Highest CPU Usage: " + process + " -> " + maxCpu);
    	}
}