package TESTCLASSES;

import org.testng.Assert;
import org.testng.annotations.Test;

import PAGECLASSES.LOGINPAGE;
import TESTBASES.BASETEST;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class LOGINTEST extends BASETEST {
	   Logger logger = LogManager.getLogger(LOGINTEST.class);
	
	@Test(priority=3)
	void login() throws InterruptedException {
		
		 logger.info("**** Starting login test ****");
	     LOGINPAGE lp=new LOGINPAGE(driver);
	 
	    logger.debug("Clicking on Sign In link");
		lp.clickSignIn();
		
	    logger.debug("Entering username");
		lp.setusername("vrinda.qa04@gmail.com");
		
		logger.debug("Entering password");
		lp.setpassword("Vrinda@34");
		
		logger.debug("Clicking on Login button");
		lp.clicklogin();
		
		logger.info("Validating login by checking page title...");
		Assert.assertEquals(driver.getTitle(), "My account - My Shop");
		logger.info("**** Login test completed successfully ****");
		
	}

}
