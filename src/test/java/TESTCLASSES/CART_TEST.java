package TESTCLASSES;

import org.testng.Assert;
import org.testng.annotations.Test;

import PAGECLASSES.CART_FUNCTIONALITY;
import TESTBASES.BASETEST;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class CART_TEST extends BASETEST {
	
	
	CART_FUNCTIONALITY cart;
	 Logger logger = LogManager.getLogger(CART_TEST.class);
	
	@Test(priority = 1)
    public void testCheckoutAndCartText() throws InterruptedException {
		  logger.info("***** Starting testCheckoutAndCartText *****");
		
       // Click on checkout
		 cart = new CART_FUNCTIONALITY(driver);
		 logger.debug("Clicking on Checkout button");
        cart.clickCheckout();
        Thread.sleep(3000); 

        // Get text from cart page
        logger.debug("Fetching confirmation text from Cart page");
        String actualText = cart.getConfirmationText();
        System.out.println("Cart Page Text" + actualText);

        // AssertioN Check expected text
        logger.info("Verifying cart page contains 'shopping-cart summary'");
        Assert.assertTrue(actualText.toLowerCase().contains("shopping-cart summary"), "Cart page not loaded correctly.");
        //Assert.assertTrue(actualText.toLowerCase().contains("failed intentionally to take screenshot"), "Cart page not loaded correctly.");
        logger.info("***** testCheckoutAndCartText completed successfully *****");
    }

   

	
	
	
	
}
