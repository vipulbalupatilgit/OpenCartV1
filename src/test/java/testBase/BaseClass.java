package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseClass {

public static WebDriver driver;
public Logger logger;
public Properties p;

	
@BeforeClass (groups={"Sanity","Master", "Regression"})
@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
	
//	Loagding config.properties file
	
	FileReader file= new FileReader("./src/test/resources/config.properties");
	p= new Properties();
	p.load(file);
	
		logger=LogManager.getLogger(this.getClass());
//		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
//		{
//			DesiredCapabilities capabilities=new DesiredCapabilities();
//			
//			//os
//			if(os.equalsIgnoreCase("windows"))
//			{
//				capabilities.setPlatform(Platform.WIN11);
//			}
//			else if (os.equalsIgnoreCase("mac"))
//			{
//				capabilities.setPlatform(Platform.MAC);
//			}
//			else
//			{
//				System.out.println("No matching os");
//				return;
//			}
//			
//			//browser
//			switch(br.toLowerCase())
//			{
//			case "chrome" :
//				driver=new ChromeDriver();
//				break;
//			case "safari" :
//				driver=new SafariDriver();
//				break;
//			default: System.out.println("No matching browser"); return;
//			}
//			
//			driver=new RemoteWebDriver(new URL("http://192.168.1.99:4444/"),capabilities);
//		}
//		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
//		    switch(br.toLowerCase()) {
//		        case "chrome":
//		            ChromeOptions chromeOptions = new ChromeOptions();
//		            chromeOptions.setPlatformName(os.equalsIgnoreCase("mac") ? "mac" : "windows");
//		            driver = new RemoteWebDriver(new URL("http://192.168.1.99:4444/"), chromeOptions);
//		            break;
//		        case "firefox":
//		            FirefoxOptions firefoxOptions = new FirefoxOptions();
//		            firefoxOptions.setPlatformName(os.equalsIgnoreCase("mac") ? "mac" : "windows");
//		            driver = new RemoteWebDriver(new URL("http://192.168.1.99:4444/"), firefoxOptions);
//		            break;
//		        case "safari":
//		            // Safari remote execution usually requires special setup
//		            SafariOptions safariOptions = new SafariOptions();
//		            driver = new RemoteWebDriver(new URL("http://192.168.1.99:4444/"), safariOptions);
//		            break;
//		        default:
//		            System.out.println("No matching remote browser");
//		            return;
//		    }
//		}

		
//		java -jar selenium-server-4.33.0.jar standalone  -----> run this command ton terminal for selenium grid

		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
		    URL gridURL = new URL("http://192.168.1.99:4444/");
		    String platform = os.equalsIgnoreCase("mac") ? "mac" : "windows";

		    switch (br.toLowerCase()) {
		        case "chrome":
		            ChromeOptions chrome = new ChromeOptions();
		            chrome.setPlatformName(platform);
		            driver = new RemoteWebDriver(gridURL, chrome);
		            break;
		        case "firefox":
		            FirefoxOptions firefox = new FirefoxOptions();
		            firefox.setPlatformName(platform);
		            driver = new RemoteWebDriver(gridURL, firefox);
		            break;
		        case "safari":
		            SafariOptions safari = new SafariOptions();
		            safari.setPlatformName(platform);
		            driver = new RemoteWebDriver(gridURL, safari);
		            break;
		        default:
		            throw new IllegalArgumentException("❌ Invalid browser: " + br);
		    }
		}



		
				
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{

			switch(br.toLowerCase())
			{
			case "chrome" :
				driver=new ChromeDriver();
				break;
			case "safari" :
				driver=new SafariDriver();
				break;
			case "firefox" :
				driver=new FirefoxDriver();
				break;
			default: System.out.println("invalid Browser"); return ;
			}
		}
		
		
		
//		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL2"));
		

	}
	
	@AfterClass (groups={"Sanity","Master", "Regression"})
	public void tearDown()
	{
		driver.quit();
	}
	public String randomString() 
	{
		@SuppressWarnings("deprecation")
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	@SuppressWarnings("deprecation")
	public String randomNumber() 
	{
		String generatedNumber=RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
	
	@SuppressWarnings("deprecation")
	public String randomAlphaNumberic() 
	{
		String generatedNumber=RandomStringUtils.randomNumeric(5);
		String generatedString=RandomStringUtils.randomAlphabetic(3);
		return (generatedString+"@"+generatedNumber);
	}
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"/screenshots/" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
	

}
