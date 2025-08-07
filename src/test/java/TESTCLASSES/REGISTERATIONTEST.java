package TESTCLASSES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import PAGECLASSES.REGISTERATION;
import TESTBASES.BASETEST;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class REGISTERATIONTEST extends BASETEST{
	  
	    REGISTERATION rp;
	    Logger logger = LogManager.getLogger(REGISTERATIONTEST.class);
	    
	    @Test(priority = 1)
	    public void testValidRegistration() throws InterruptedException {
	    	logger.info("**** Starting testValidRegistration ****");
	        rp = new REGISTERATION(driver); // make sure it's fresh for every run

	        //driver.get("http://automationpractice.pl/index.php");
	        logger.debug("Clicking on Sign In");
	        rp.clickSignIn();
	        
	        Thread.sleep(3000);
	        
	        logger.debug("Entering email: " );
	        rp.enterEmail(randomString() + "@gmail.com");
	        
	        logger.debug("Clicking Create Account");
	        rp.clickCreateAccount();
	        Thread.sleep(4000); 
	        
	        logger.debug("Entering First Name: ");
	        rp.enterFirstname(randomString());
	        
	        logger.debug("Entering Last Name: " );
	        rp.enterLastname(randomString() );
	        
	        
	        logger.debug("Entering Password: " );
	        rp.enterPassword(randomString() );
	        // rp.selectDOB("10", "12", "2010"); // Optional
	        
	        logger.debug("Clicking Register");
	        rp.clickRegister();

//	        String currentUrl = driver.getCurrentUrl();
//	        
//	        Assert.assertTrue(currentUrl.contains("my-account"), "Registration not successful");
	        logger.debug("Clicking Sign Out");
	        rp.clickSignOut();
	        logger.info("**** testValidRegistration completed successfully ****");
	    }
	  


//	    @DataProvider(name = "registrationData")
//	    public Object[][] registrationTestData() {
//	        return new Object[][]{
//	            {"Vrinda", "Tyagi", "vrinda.qa1000@gmail.com", "Vrinda@1234"},
//	            {"Aman", "Singh", "aman.qa101@gmail.com", "Aman@123"},
//	            {"Riya", "Verma", "riya.qa102@gmail.com", "Riya@123"}
//	        };
//	    }

	  
	}