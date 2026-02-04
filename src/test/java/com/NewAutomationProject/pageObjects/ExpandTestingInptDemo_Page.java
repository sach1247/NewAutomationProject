package com.NewAutomationProject.pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
	
	public class ExpandTestingInptDemo_Page {
	    
	    private WebDriver driver;
	    private WebDriverWait wait;

	    // Constructor to initialize driver and WebDriverWait
	    public ExpandTestingInptDemo_Page(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Set default wait
	    }

	    // Scroll until an element is in view
	    public void scrollSearchDemo(WebElement scrollLongPage) {
	        try {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", scrollLongPage);
	            System.out.println("Scrolled successfully to element.");
	        } catch (Exception e) {
	            System.err.println("Scrolling failed: " + e.getMessage());
	        }
	    }

	    // Click on web input field with wait
	    public void webInputDemoClick(WebElement webInput) {
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(webInput)).click();
	            System.out.println("Successfully clicked on web input.");
	        } catch (Exception e) {
	            System.err.println("Click action failed: " + e.getMessage());
	        }
	    }

	    // Scroll to clear input field
	    public void clearInputScrollBtnDemo(WebElement scrollUptoClearInput) {
	        try {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", scrollUptoClearInput);
	            System.out.println("Scrolled to clear input field.");
	        } catch (Exception e) {
	            System.err.println("Scrolling failed: " + e.getMessage());
	        }
	    }

	    // Click on Date Picker and enter a date
	    public void datePickerClickAndEnter(WebElement datePickerDemoClick, String date) {
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(datePickerDemoClick)).sendKeys(date);
	            System.out.println("Entered date: " + date);
	        } catch (Exception e) {
	            System.err.println("Date picker failed: " + e.getMessage());
	        }
	    }

	    // Click on OTP/Login Page button with retry logic
	    public void clickLoginPageClick(WebElement otpDemo) {
	        for (int i = 0; i < 3; i++) { // Retry mechanism
	            try {
	                wait.until(ExpectedConditions.elementToBeClickable(otpDemo)).click();
	                System.out.println("Successfully clicked on login/OTP button.");
	                return; // Exit loop if successful
	            } catch (StaleElementReferenceException e) {
	                System.err.println("Stale element detected, retrying...");
	            } catch (Exception e) {
	                System.err.println("Click action failed: " + e.getMessage());
	            }
	        }
	    }

	    // Scroll until an element (Practise Text) is visible
	    public void scrolledUptoPractiseText(WebElement scrollUptoPractiseText) {
	        try {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", scrollUptoPractiseText);
	            System.out.println("Scrolled to Practise Text.");
	        } catch (Exception e) {
	            System.err.println("Scrolling failed: " + e.getMessage());
	        }
	    }

	    // Enter username with explicit wait
	    public void usernameEnterDemo(WebElement usernameDemo, String user) {
	        try {
	            wait.until(ExpectedConditions.visibilityOf(usernameDemo)).sendKeys(user);
	            System.out.println("Entered username: " + user);
	        } catch (Exception e) {
	            System.err.println("Username entry failed: " + e.getMessage());
	        }
	    }

	    // Enter password with explicit wait
	    public void passwordEnterDemo(WebElement passwordDemo, String pass) {
	        try {
	            wait.until(ExpectedConditions.visibilityOf(passwordDemo)).sendKeys(pass);
	            System.out.println("Entered password.");
	        } catch (Exception e) {
	            System.err.println("Password entry failed: " + e.getMessage());
	        }
	    }

	    // Click login button with retry
	    public void loginBtnDemo(WebElement loginBtn) {
	        for (int i = 0; i < 3; i++) {
	            try {
	                wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
	                System.out.println("Successfully clicked login button.");
	                return;
	            } catch (StaleElementReferenceException e) {
	                System.err.println("Stale element detected, retrying...");
	            } catch (Exception e) {
	                System.err.println("Login button click failed: " + e.getMessage());
	            }
	        }
	    }
	
	// Click OTP link with retries
    public void clickOnOtpLink(WebElement otpDemo) {
        for (int i = 0; i < 3; i++) { // Retry mechanism
            try {
                WebElement otpElement = wait.until(ExpectedConditions.elementToBeClickable(otpDemo));
                otpElement.click();
                System.out.println("Successfully clicked on OTP link.");
                return;
            } catch (StaleElementReferenceException e) {
                System.err.println("StaleElementException detected, retrying...");
            } catch (Exception e) {
                System.err.println("Failed to click OTP link: " + e.getMessage());
            }
        }
    }

    // Scroll to a specific text section (longText2)
    public void scrollUptoLogText2(WebElement longText2) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOf(longText2));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            System.out.println("Scrolled to longText2.");
        } catch (Exception e) {
            System.err.println("Scrolling failed: " + e.getMessage());
        }
    }

    // Enter email into the email field with explicit wait
    public void enterEmailDemo(WebElement emailTextOtp, String email) {
        try {
            WebElement emailField = wait.until(ExpectedConditions.visibilityOf(emailTextOtp));
            emailField.clear(); // Clear before entering text (if needed)
            emailField.sendKeys(email);
            System.out.println("Entered email: " + email);
        } catch (Exception e) {
            System.err.println("Failed to enter email: " + e.getMessage());
        }
    }

    // Click Send OTP button with wait
    public void clickOnOtpLink2(WebElement clickSendOtp) {
        try {
            WebElement otpButton = wait.until(ExpectedConditions.elementToBeClickable(clickSendOtp));
            otpButton.click();
            System.out.println("Clicked on Send OTP button.");
        } catch (Exception e) {
            System.err.println("Failed to click Send OTP button: " + e.getMessage());
        }
    }
}


