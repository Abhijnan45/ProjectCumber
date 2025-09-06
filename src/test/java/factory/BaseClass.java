package factory;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.apache.logging.log4j.Logger;

public class BaseClass {

	static WebDriver driver;
	static Properties p;
	static Logger logger;

	public static WebDriver browserinitialization() throws IOException
	      {
	    	  p = getProperties();
	    	  String executionEnv = p.getProperty("execution_env");
	    	  String browser = p.getProperty("browser");
	    	  String os = p.getProperty("os");
	    	  
	    	  
	      
	if (executionEnv.equalsIgnoreCase("remote"))
	{
		DesiredCapabilities dc = new DesiredCapabilities();
		
		switch (os) {
		case "windows": dc.setPlatform(Platform.WIN10);
			break;
		case "Mac": dc.setPlatform(Platform.MAC);
		break;
		case "Linux": dc.setPlatform(Platform.LINUX);
		break;

		default: System.out.println("No matching os");
			return null;
		}
			
			switch (browser) {
			case "chrome": dc.setBrowserName("chrome");
			break;
			case "Edge": dc.setBrowserName("edge");
			break;
			case "firefox": dc.setBrowserName("firefox");
			break;
			
			default: System.out.println("No matching browser");
			return null;
			}
			
			driver =new RemoteWebDriver(new URL("https:/localhost:4444/wd/hub"),dc);
			}
	
			else if(executionEnv.equalsIgnoreCase("local"))
			{
				switch(browser.toLowerCase())
				{
				case "chrome": driver = new ChromeDriver();
				break;
				case "edge": driver = new EdgeDriver();
				break;
				case "firefox": driver = new FirefoxDriver();
				break;
				default:System.out.println("no matching browser"); return null;
				}
				
				}
			
	     driver.manage().deleteAllCookies();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	     driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
	     return driver;
		}
	      
		public static WebDriver getDriver()
		{
			return driver;
		}
		
		public static Properties getProperties() throws IOException
		{
			FileReader fr = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
			p = new Properties();
			p.load(fr);
			return p;
		}
		
		public static Logger getlogger()
		{
			logger =LogManager.getLogger();
			return logger;
		}
		    
		public static String randomeString()
		{
			String generatedString=RandomStringUtils.randomAlphabetic(5);
			return generatedString;
		}
		
		
		public static String randomeNumber()
		{
			String generatedString=RandomStringUtils.randomNumeric(10);
			return generatedString;
		}
		
			
		public static String randomAlphaNumeric()
		{
		String str=RandomStringUtils.randomAlphabetic(5);
		 String num=RandomStringUtils.randomNumeric(10);
		return str+num;
		}
		  
	      
	 
	      
	      }
		
