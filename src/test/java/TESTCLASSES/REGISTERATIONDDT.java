package TESTCLASSES;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import PAGECLASSES.REGISTERATION;

import TESTBASES.BASETEST;
import UTILITIES.EXCELUTILS;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
//DDT CODE
public class REGISTERATIONDDT extends BASETEST{
	
	 Logger logger = LogManager.getLogger(REGISTERATIONDDT.class);
	 
	 @Test
	    public void registrationUsingExcel() throws IOException, InterruptedException {
	      logger.info("***** Starting Data-Driven Registration Test *****");
		
	
		String filepath=(System.getProperty("user.dir")+"./Test Data/Registration.xlsx");
		
		int rows=EXCELUTILS.getRowCount(filepath, "Sheet1");
		for(int i=1;i<=rows;i++) {
			
			//read data from excel
			  String email = randomString() + "@gmail.com";
	            String firstname = EXCELUTILS.getCellData(filepath, "Sheet1", i, 1);
	            String lastname = EXCELUTILS.getCellData(filepath, "Sheet1", i, 2);
	            String password = EXCELUTILS.getCellData(filepath, "Sheet1", i, 3);
	            
	            REGISTERATION regpage = new REGISTERATION(driver);
	            regpage.clickSignIn();
	            regpage.enterEmail(email);
	            regpage.clickCreateAccount();
	            regpage.enterFirstname(firstname);
	            regpage.enterLastname(lastname);
	            regpage.enterPassword(password);
	            regpage.clickRegister();
	            regpage.clickSignOut();
	            logger.info("Registration completed for: " + email);
	            
	         
		}
	
		  logger.info("***** All Excel registrations processed *****");
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	  
}