package PAGECLASSES;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;

import TESTBASES.BASETEST;
	public class CART_FUNCTIONALITY extends BASETEST {

	    WebDriver driver;
	    
	    // Constructor
	    public CART_FUNCTIONALITY(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Locators
	    By checkoutButton = By.xpath("//*[@id='header']/div[3]/div/div/div[3]/div/a");
	    By confirmationText = By.xpath("//*[@id='cart_title']");

	   
	    //  click on checkout button
	    public void clickCheckout() {
	        driver.findElement(checkoutButton).click();
	    }

	    // get confirmation text from cart page
	    public String getConfirmationText() {
	        return driver.findElement(confirmationText).getText();
	    }
	}


