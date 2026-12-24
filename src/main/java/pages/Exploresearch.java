package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class Exploresearch {
		
	WebDriver driver;
	private Elementutils utils;
	
	private By Exploremenu = By.xpath("//a[text()=\"Explore\"]");
	
	private By Exploresearch = By.xpath("(//input[@type=\"text\"])[1]");
	
	private By Explorecity = By.xpath("(//input[@type=\"text\"])[2]");
	
	private By searchbtn = By.xpath("//button[@type=\"submit\"]");
	
	private By Nobusiness = By.xpath("//h3[text()=\"No businesses found\"]");
	
    private By Businessname1 = By.xpath("//h3[text()=\"IronForge Fitness Club\"]");
	
	private By Businessname2 = By.xpath("(//p[@class=\"mt-1.5 flex items-center gap-1.5 text-xs text-stone-500\"])[1]");
	
	private By Businessname3 = By.xpath("//h3[text()=\"Spice Route Kitchen\"]");
	
	public Exploresearch( WebDriver driver) {
		this.driver = driver;
		this.utils= new Elementutils(driver);

    }
	
	public void clickExplore() {
		utils.click(Exploremenu);
	}
	
	public void enterBusinessname(String Businessname) {
		utils.sendKeys(Exploresearch, Businessname);
	}
	
	public void enterBusinesslocation(String Location) {
		utils.sendKeys(Explorecity, Location);
	}
	
	public void clickSearch() {
		utils.click(searchbtn);
		
	}
	
	public boolean isBusinessDisplayed() {
	    return utils.isDisplayed(Nobusiness);	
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
