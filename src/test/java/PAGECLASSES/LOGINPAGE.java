package PAGECLASSES;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LOGINPAGE {
	WebDriver driver;

	//constructor
	public LOGINPAGE(WebDriver driver){//PARAMETERISE CONSTRUCTOR
		this.driver=driver;
	}
	
	//locators
	By signInLink = (By.xpath("//*[@id=\"header\"]/div[2]/div/div/nav/div[1]/a"));
	By text_Emailaddress=By.xpath("//*[@id='email']");
	By text_password=By.xpath("//*[@id='passwd']");
	By button_signin=By.xpath("//*[@id='SubmitLogin']");	
	
	

	//ACTIONS
	 public void clickSignIn() {
	        driver.findElement(signInLink).click();
	    }
	public void setusername(String user) {
		driver.findElement(text_Emailaddress).sendKeys(user);
	}

	public void setpassword(String pwd) {
		driver.findElement(text_password).sendKeys(pwd);
	}

	public void clicklogin() {
		driver.findElement(button_signin).click();
	}
	
	
	
}
