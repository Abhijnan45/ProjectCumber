package stepDefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.AccountRegistrationPage;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;

public class Registrationsteps {
	
	WebDriver driver;
	HomePage hp;
	LoginPage lp;
	MyAccountPage mp;
	AccountRegistrationPage accrp;
	
	@Given("the user navigates to Register Account page")
	public void the_user_navigates_to_register_account_page() {
	    // Write code here that turns the phrase above into concrete actions
		hp=new HomePage(BaseClass.getDriver());
    	hp.clickmyaccount();
        hp.clickregister();
                   
	}

	@When("the user enters the details into below fields")
	public void the_user_enters_the_details_into_below_fields(io.cucumber.datatable.DataTable dataTable) {
	    // Write code here that turns the phrase above into concrete actions
	    // For automatic transformation, change DataTable to one of
	    // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
	    // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
	    // Double, Byte, Short, Long, BigInteger or BigDecimal.
	    //
	    // For other transformations you can register a DataTableType.
	    Map<String , String> dataMap = dataTable.asMap(String.class , String.class);
	    
	    accrp = new AccountRegistrationPage(BaseClass.getDriver());
	    accrp.inputfisrtname(dataMap.get("firstName"));
	    accrp.inputLasttname(dataMap.get("lastName"));
	    accrp.inputEmail(BaseClass.randomAlphaNumeric()+ "@gmail.com");
	    accrp.inputtelephone(dataMap.get("telephone"));
	    accrp.inputpwd(dataMap.get("password"));
	    accrp.inputcfpwd(dataMap.get("password"));
	    
	}

	@When("the user selects Privacy Policy")
	public void the_user_selects_privacy_policy() {
	    // Write code here that turns the phrase above into concrete actions
	    accrp.checkbox();
	}

	@When("the user clicks on Continue button")
	public void the_user_clicks_on_continue_button() {
	    // Write code here that turns the phrase above into concrete actions
	    accrp.buttoncont();
	}

	@Then("the user account should get created successfully")
	public void the_user_account_should_get_created_successfully() {
	    // Write code here that turns the phrase above into concrete actions
	    String confirmmsg = accrp.msgconfirmation();
	}



}
