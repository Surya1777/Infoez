package pages;

import java.time.Duration;

import javax.xml.xpath.XPath; 

import org.apache.velocity.app.event.ReferenceInsertionEventHandler.referenceInsertExecutor;
import org.jsoup.internal.FieldsAreNonnullByDefault;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.Elementutils;

public class Homepage {
	
	WebDriver driver;
	private Elementutils utils;
	
	private By Signin = By.xpath("//button[@type=\"submit\"]");
	
	private By Signbtn = By.xpath("(//span[text()=\"Sign in\"])[1]");
	
    private By searchBusiness = By.xpath("//input[@type=\"text\"]");
	
	private By searchButton = By.xpath("//span[text()=\"Search\"]");
	
	private By Infoez = By.xpath("(//a[@data-discover=\"true\"])[1]");
	
	private By Nobusiness = By.xpath("//h3[text()=\"No businesses found\"]");
	
	private By Businessname1 = By.xpath("//h3[text()=\"IronForge Fitness Club\"]");
	
	private By Businessname2 = By.xpath("(//p[@class=\"mt-1.5 flex items-center gap-1.5 text-xs text-stone-500\"])[1]");
	
	private By Businessname3 = By.xpath("//h3[text()=\"Spice Route Kitchen\"]");
	
	public Homepage( WebDriver driver) {
		this.driver = driver;
		this.utils= new Elementutils(driver);

    }
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
   public void enterBusinessname(String Businessname) {
		
		utils.sendKeys(searchBusiness,Businessname);
    }
        
    public void Clicksearchbtn() {
    	
    	utils.click(searchButton);
    }
    
    public void clickSignin() {
		
		utils.click(Signin);
	}
    
    public void Clicksignbtn() {
    	utils.click(Signbtn);
    }
    
    public boolean isBusinessDisplayed() {
    	return utils.isDisplayed(Nobusiness);
    }
    
    public boolean isHomepageDisplayed() {
		return utils.isDisplayed(Infoez);	
	}
    
    public boolean isIronforgeDisplayed() {
    	return utils.isDisplayed(Businessname1);
    }
    
    public boolean isChennaiDisplayed() {
    	return utils.isDisplayed(Businessname2);
    }
    
    public boolean isSpicekitechDisplayed() {
    	return utils.isDisplayed(Businessname3);
    }
		
}
    