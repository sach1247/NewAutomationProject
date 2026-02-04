package com.NewAutomationProject.testCases;

import org.testng.annotations.Test;

import com.NewAutomationProject.BaseClass.BaseClass5;
import com.NewAutomationProject.pageObjects.BlogSpot_AutomationPractise_Page;



public class TC_001_BlogSpot_AutomationPractise_Test extends BaseClass5 {
	
	
	
	public BlogSpot_AutomationPractise_Page p;
	
	
	@Test(dataProvider = "blogSpotData", dataProviderClass = BaseClass5.class)
	public void BlogSpot_AutomationPractise_Page_Validation(String name,String email,String phone,String address) throws InterruptedException
	{
		p=new BlogSpot_AutomationPractise_Page(driver);
		
		// to fail the test case intentionally
		
		
		
		p.nameField(name);
		//log.info("successfully has entered the name into the field");
		log.info("Entered name: " + name);
		
		p.emailField(email);
		//log.info("successfully has entered the email field");
		log.info("Entered email: " + email);
		
		
		p.phoneField(phone);
		log.info("Entered phonr: " + phone);
		
		
		p.textAreaAdd(address);
		log.info("Entered address: " + address);
		
		p.raionBtnDemo();
		log.info("successfully has count the total numbers of the radion btns"); 
		
		p.raionBtnDemo();
		log.info("successfully has selected the female radio btn");
		
		p.scrollPage();
		log.info("successfully has scrolled the page upto gender text");
		
		p.checkboxesCountDemo();
		log.info("total number of the checkboxes counted successfully on the webpage");
		
		p.selectCheckBox();
		log.info("successfully has selected the Checkbox");
		
		p.dropDwonHandDemo();
		log.info("successfully has selected the dropDown option from the list");
		
		p.scrollBeforeDatePicker();
		log.info("successfully has scrolled before the datepicker");
		
		p.datepickerClickDemo();
		log.info("successfully has handled the datepicker operation");
		
		p.secondDatepickerHandlingDemo();
		log.info("successfully handled the second datepicker on the webpage");
		
	//	p.tabsHandlingDemo();
		//log.info("successfully has handled the tabs");
		
		p.dynamicBtnHandlingDemo();
		log.info("successfully has handled the dynamic webtable demo");
		
		p.AlertConfDemo();
		log.info("successfully has handled the confirmation alert");
		
		//p.tabClickAndGetTitleUrl();
		//Assert.assertEquals(driver.getTitle(), "Automation Testing Practice");
		//log.info("successfully has opend the new window and got the title and the current page url");
		
	//	p.newWindowPopupsDemo();
		//Assert.assertEquals(driver.getTitle(), false);
		//log.info("successfully has handled the new window popus and validate the title");
		
		//p.scrollMouseHover();
		//log.info("successfully has scrolled the page to handle the mouse operation");
		
		p.MouseHoverDemo();
		log.info("successfully has handled the mouse hover operation");
		
	    p.doubleClickDemo();
		log.info("successfully has performed the double click operation");
		
		p.DragAndDropEle();
		log.info("successfully has drag and the drop the element");
		
		p.sliderHandlingDemo();
		log.info("successfully has handled the slider on both the axis positive x and negative x");
		
		p.uploadSingleFileDemo();
		log.info("successfully has upload the single file on the webpage");
		
		p.multipleFileUploadDemo();
		log.info("successfully has upload the multiples files on the webpage");
		
		p.getLinksCount();
		log.info("successfully has count the all links on the webpage");
		
		p.printAllLinks();
		log.info("successfully has printed all the links which are on the webpage");
		
		p.getBrokenLinksCount();
		log.info("successfully has got and count the broken links");
		
		p.staticEleCountDemo();
		log.info("counted the static elements and print also");
		
		
		p.getThirdCulnDataStaticTable();
		log.info("successfully has got the third column elements and its text also");
		
		p.CookiesHandling();
		log.info("successfully has handled the all cookies operation");
		
		p.dyanmicWebtableHandlingDemo();
		System.out.println("successfully has handled the dyanamic webtable and retrive all the elements from the dynamic webtable");
		
		//p.highestCpuUsageDynWebtable();
		//System.out.println("successfully has retrieved the highest CPU Usage");
		
		
	}

}
