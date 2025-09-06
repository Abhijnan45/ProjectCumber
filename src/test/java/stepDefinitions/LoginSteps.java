package stepDefinitions;

import org.apache.poi.poifs.crypt.DataSpaceMapUtils.DataSpaceMap;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Utility.DataReader;
import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;

public class LoginSteps {
	
	WebDriver driver;
    HomePage hp;
    LoginPage lp;
    MyAccountPage macc;
 
    List<HashMap<String, String>> datamap ; 
	
    @Given("the user navigates to login page")
    public void the_user_navigates_to_login_page() {
        

	  
	    BaseClass.getlogger().info("Go to my account statted");
	    hp = new HomePage(BaseClass.getDriver());
	    
	    hp.clickmyaccount();
	    hp.clicklogin();
	}

	@When("user enters email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String pwd) {
	    
        BaseClass.getlogger().info("Entering email and password.. ");
    	
    	lp=new LoginPage(BaseClass.getDriver());
       	lp.setemail(email);
        lp.setpwd(pwd);
	}

	@When("the user clicks on the Login button")
	public void the_user_clicks_on_the_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		 lp.clkbtn();
	     BaseClass.getlogger().info("clicked on login button...");
	}

	@Then("the user should be redirected to the MyAccount Page")
	public void the_user_should_be_redirected_to_my_accountpage() {
	   
		macc=new MyAccountPage(BaseClass.getDriver());
		boolean targetpage=macc.ismyaccountpageexists();
				
		Assert.assertEquals(targetpage, true);
	}
	
	@Then("the user should be redirected to the MyAccount Page by passing email and password with excel row {string}")
	public void the_user_should_be_redirected_to_the_my_account_page_by_passing_email_and_password_with_excel_row(String rows) {
	   
	    datamap = DataReader.data(System.getProperty("user.dir")+ "\\testdata\\Opencart_LoginData.xlsx", "Sheet1");
	    int index = Integer.parseInt(rows)-1;
	    String email =datamap.get(index).get("username");
	    String pwd =datamap.get(index).get("password");
	    String res =datamap.get(index).get("res");
	    
	    lp =new LoginPage(BaseClass.getDriver());
	    lp.setemail(email);
	    lp.setpwd(pwd);
	    
	    lp.clkbtn();
	    macc = new MyAccountPage(BaseClass.getDriver());
	    try {
	   boolean targetpage= macc.ismyaccountpageexists();
	   System.out.println("target page" + targetpage);
	   if(res.equalsIgnoreCase("Valid"))
	   {
		   if(targetpage==true)
		   {
			   MyAccountPage mypage = new MyAccountPage(BaseClass.getDriver());
			   mypage.clicklogout();
			   Assert.assertTrue(true);
		   }
		   else
		   {
			   Assert.assertTrue(false);
		   }
		 }
	   if(res.equalsIgnoreCase("Invalid"))
	   {
		   if(targetpage==true)
		   {
			   macc.clicklogout();
			   Assert.assertTrue(false);
		   }
		   else {
			   Assert.assertTrue(true);
		   }
	   }
	    }catch(Exception e)	   {
	 	   Assert.assertTrue(false);
	    }
	    
	    
	    
	}


}
