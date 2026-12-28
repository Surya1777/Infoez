package pages;

import javax.xml.xpath.XPath; 

import org.apache.velocity.app.event.ReferenceInsertionEventHandler.referenceInsertExecutor;
import org.jsoup.internal.FieldsAreNonnullByDefault;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilities.Elementutils;
public class Loginpage {

	WebDriver driver;
	private Elementutils utils;
	
	private By Email = By.xpath("//input[@type=\"email\"]");
	
	private By Password = By.xpath("//input[@type=\"password\"]");
	
	private By Signin = By.xpath("//button[@type=\"submit\"]");
	
	private By Infoez = By.xpath("(//span[text()=\"Infoez\"])[1]");
	
	private By Welcomeback = By.xpath("//p[text()=\"Welcome back\"]");
	
	private By Signbtn = By.xpath("//*[@id=\"root\"]/header/div/div/div/div/button[1]");
	
	private By Invalid = By.xpath("//p[text()=\"Invalid email\"]");
	
	
	public Loginpage( WebDriver driver) {
		this.driver = driver;
		this.utils= new Elementutils(driver);
    }
	
	public void enterUsername(String username) {
		
		utils.sendKeys(Email,username);
	}
		
	public void enterPassword(String password) {
			
		utils.sendKeys(Password, password);
    }
	
	public void clickSignin() {
		
		utils.click(Signin);
	}
	
	public void ClickSignbtn() {
		
		utils.click(Signbtn);
	}
	
	public void validLogin() {
		enterUsername("customer@infoez.com");
		enterPassword("Customer@123");
		clickSignin();
	
		
	}
	public boolean isLoginpageDisplayed() {
		return utils.isDisplayed(Infoez);
		
	}
	
	public boolean isHomepageDisplayed() {
		return utils.isDisplayed(Welcomeback);
		
	}
	
	public boolean isInvalidDisplayed() {
		return utils.isDisplayed(Invalid);
	}
	
    

	
	
	
		
}