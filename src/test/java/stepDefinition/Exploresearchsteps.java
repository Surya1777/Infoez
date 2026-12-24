package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Drivefactory.driveFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Exploresearch;
import pages.Homepage;
import pages.Loginpage;

public class Exploresearchsteps {
	

	WebDriver driver;
	Exploresearch e;
	Loginpage L;
    

	@When("User clicks explore")
	public void user_clicks_explore() {
		
		driver = driveFactory.getDriver();
		L = new Loginpage(driver);
        L.ClickSignbtn();
        L.validLogin();
        e= new Exploresearch(driver);
	    
	}
	
	@When("User enter invalid and valid business name in the search box {string}")
	public void user_enter_invalid_and_valid_business_name_in_the_search_box(String Businessname) {
		e.enterBusinessname(Businessname);
	    
	}
	
	@When("User enter invalid and valid business Location in the search box {string}")
	public void user_enter_invalid_and_valid_business_location_in_the_search_box(String Location) {
	    e.enterBusinesslocation(Location);
	}
	
	@When("User clicks the Search button")
	public void user_clicks_the_search_button() {
		e.clickSearch();
	}
	
	@Then("Explore Search results should be displayed {string}")
	public void explore_search_results_should_be_displayed(String Result) {
		
		if (Result.equals("InValid1")) {
			 Assert.assertFalse( e.isBusinessDisplayed(),"Business is displayed");
	}  else if(Result.equals("InValid2")) {
		     Assert.assertFalse( e.isBusinessDisplayed(),"Business is displayed");
	}  else if(Result.equals("InValid3")) {
		     Assert.assertFalse( e.isBusinessDisplayed(),"Business is displayed");
	}  else if(Result.equals("Valid1")) {
		     Assert.assertTrue( e.isIronforgeDisplayed(),"No businesses match all of these filters");
	}  else if(Result.equals("Valid2")) {
		     Assert.assertTrue( e.isChennaiDisplayed(),"No businesses match all of these filters");
	}  else if(Result.equals("Valid3")) {
		     Assert.assertTrue( e.isSpicekitechDisplayed(),"No businesses match all of these filters");
	} 
}
}