package stepDefinitions;

import java.io.IOException;
import java.util.Properties;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;

public class Hooks {
	
	 WebDriver driver;
	  Properties P;
	  @Before
	  public void setup() throws IOException
	  {
		  driver= BaseClass.browserinitialization();
		  P = BaseClass.getProperties();
		  driver.get(P.getProperty("appURL"));
		  driver.manage().window().maximize();
		   
		  
	  }
	  
	  @After
	  public void tearDown(Scenario scenario)
	  {
		  driver.quit();
	  }
	  
	  @AfterStep
	    public void addScreenshot(Scenario scenario) {
	        
	    	// this is for cucumber junit report
	        if(scenario.isFailed()) {
	        	
	        	TakesScreenshot ts=(TakesScreenshot) driver;
	        	byte[] screenshot=ts.getScreenshotAs(OutputType.BYTES);
	        	scenario.attach(screenshot, "image/png",scenario.getName());
	        	
	        	
	        	
	        }}
}
