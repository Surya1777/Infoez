package stepDefinition;

import org.testng.Assert; 

import Drivefactory.driveFactory;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Loginpage;

public class Loginsteps {
	
	WebDriver driver;
	Loginpage L;

	@Given("the user launch the application")
	public void the_user_launch_the_application() {
	    
		driver = driveFactory.getDriver();
        L =new Loginpage(driver);		
	}
	
	@Given("User click Sign button")
	public void user_click_sign_button() {
		
		L.ClickSignbtn();
	   
	}
	
	@When("the user enter username {string}")
	public void the_user_enter_username(String username) {
		
	   L.enterUsername(username);
	}
	
	@When("the user enter password {string}")
	public void the_user_enter_password(String password) {
	  
		L.enterPassword(password);
	}
	
	@When("user click on login button")
	public void user_click_on_login_button() {
	   
		L.clickSignin();
	}
	
	@Then("the user redirected the home page {string}")
	public void the_user_redirected_the_home_page(String HomePage) {
		
		if (HomePage.equals("InValid1")) {
			Assert.assertFalse(L.isHomepageDisplayed(), "User should not be logged in");
		} else if (HomePage.equals("InValid2")) {
			Assert.assertFalse(L.isHomepageDisplayed(),"User should not be logged in");
		} else if (HomePage.equals("InValid3")) {
			Assert.assertFalse( L.isHomepageDisplayed(),"User should not be logged in");
		}  else if (HomePage.equals("InValid5")) {
			Assert.assertFalse(L.isHomepageDisplayed(),"User should not be logged in");
		} else if (HomePage.equals("InValid6")) {
			Assert.assertFalse( L.isHomepageDisplayed(),"User should not be logged in");
		} else if(HomePage.equals("Valid")) {
			Assert.assertTrue( L.isHomepageDisplayed(),"Not displayed");
		}
	
		
		
	}
}
