package PAGECLASSES;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class REGISTERATION {
	  WebDriver driver;

	    // Constructor
	    public REGISTERATION(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Locators
	    By signInLink = (By.xpath("//*[@id=\"header\"]/div[2]/div/div/nav/div[1]/a"));
	    By emailField = By.id("email_create");
	    By createAccountBtn = By.id("SubmitCreate");

	    By genderMrs = By.id("id_gender2");
	    By firstNameField = By.id("customer_firstname");
	    By lastNameField = By.id("customer_lastname");
	    By passwordField = By.id("passwd");
	    By dobDay = By.id("days");
	    By dobMonth = By.id("months");
	    By dobYear = By.id("years");

	    By registerBtn = By.id("submitAccount");
	    By signOutLink = By.className("logout"); // class name for Sign out

	  

	  //  By errorAlert = By.xpath("//div[@class='alert alert-danger']");

	    // Actions
	    public void clickSignIn() {
	        driver.findElement(signInLink).click();
	    }

	    public void enterEmail(String email) {
	        driver.findElement(emailField).sendKeys(email);
	    }

	    public void clickCreateAccount() {
	        driver.findElement(createAccountBtn).click();
	    }

	    public void selectGender() {
	        driver.findElement(genderMrs).click();
	    }

	    public void enterFirstname(String fname) {
	        driver.findElement(firstNameField).sendKeys(fname);
	    }

	    public void enterLastname(String lname) {
	        driver.findElement(lastNameField).sendKeys(lname);
	    }

	    public void enterPassword(String pwd) {
	        driver.findElement(passwordField).sendKeys(pwd);
	    }

	    public void selectDOB(String day, String month, String year) {
	        driver.findElement(dobDay).sendKeys(day);
	        driver.findElement(dobMonth).sendKeys(month);
	        driver.findElement(dobYear).sendKeys(year);
	    }

	    public void clickRegister() {
	        driver.findElement(registerBtn).click();
	    }
	    public void clickSignOut() {
	        driver.findElement(signOutLink).click();
	    }

	    //public String getErrorMessage() {
	      //  return driver.findElement(errorAlert).getText();
	   // }

	 
	    }
	



