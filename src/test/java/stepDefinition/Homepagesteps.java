package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Drivefactory.driveFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Homepage;
import pages.Loginpage;


public class Homepagesteps {
	

	WebDriver driver;
	Homepage h;
	Loginpage L;
	
	@Given("User is on home page")
	public void user_is_on_home_page() {
		driver = driveFactory.getDriver();
		L = new Loginpage(driver);
        L.ClickSignbtn();
        L.validLogin();
        h= new Homepage(driver);
       
	}
	
	
	@When("User enter valid business in the search box {string}")
	public void user_enter_valid_business_in_the_search_box(String Businessname) { 
	     h.enterBusinessname(Businessname);
	}
	
	@When("User clicks the home Search button")
	public void user_clicks_the_home_search_button() { 
		
	    h.Clicksearchbtn();
	}
	@Then("Homepage search results should be displayed {string}")
	public void homepage_search_results_should_be_displayed(String Result) { 
		if (Result.equals("InValid1")) {
			 Assert.assertFalse( h.isBusinessDisplayed(),"Business is displayed");
	}  else if(Result.equals("InValid2")) {
		     Assert.assertFalse( h.isBusinessDisplayed(),"Business is displayed");
	}  else if(Result.equals("InValid3")) {
		     Assert.assertFalse( h.isBusinessDisplayed(),"Business is displayed");
	}  else if(Result.equals("Valid1")) {
		     Assert.assertTrue( h.isIronforgeDisplayed(),"No businesses match all of these filters");
	}  else if(Result.equals("Valid2")) {
		     Assert.assertTrue( h.isChennaiDisplayed(),"No businesses match all of these filters");
	}  else if(Result.equals("Valid3")) {
		     Assert.assertTrue( h.isSpicekitechDisplayed(),"No businesses match all of these filters");
	} 
	    
	}
}


