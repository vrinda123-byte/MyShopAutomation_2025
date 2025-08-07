package TESTBASES;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import java.util.Date;


public class BASETEST {
public WebDriver driver;

public Properties p;
Logger logger;
@BeforeClass
@Parameters({"browser"})

	    public void setup(String br) throws InterruptedException, IOException {
		FileInputStream file=new FileInputStream("./src/test/resources/config.properties");
		p=new Properties();
		//Properties ek Java ka built-in class hai jo key-value pair read karta hai//Jaise config.properties file mein likha hota hai
		p.load(file);
		//file se sab key-value pairs load karo aur p mein store karo//Ab aap program ke andar ye data use kar sakte ho
		
		//loading log4j file
		logger=LogManager.getLogger(this.getClass());//log4j
		
	
	   switch(br.toLowerCase()) {
	   case "chrome":
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new");
		
	    driver=new ChromeDriver();
	
	
		break;
		case "edge":
		driver=new EdgeDriver();
		break;
	    case"firefox":
	    driver=new FirefoxDriver();
		break;
	    default:
		System.out.println("invalid browser name");
		break;
	}
		
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 driver.get(p.getProperty("appURL"));
		 driver.manage().window().maximize();
	
	}
      public String captureScreen(WebDriver driver, String tname) throws IOException//DONT PASS WEBDRIVER ,DRIVER ALAG SE NICHE

    {
    	  
	String timeStamp= new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());//DATE IS A CLASS FROM JAVA WHICH RETURN DATE AND TIME
	TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
	File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
	
	String targetFilepath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_"+ timeStamp + ".png";
	File targetFile=new File(targetFilepath);
	sourceFile.renameTo(targetFile);
	return  targetFilepath;
	
	
}
      
    public String randomString() {//this will change random data automatically without giving error like email for eg you write xyzab bcoz 5 is given in bracket so next time when e mail is required it automatically changed this to artyv so that error will not show
	String generatedString=RandomStringUtils.randomAlphabetic(5);
	return generatedString;
}
     @AfterClass
     public void teardown() {
     driver.quit();	
}



}






