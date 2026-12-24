package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class Footerlinkspage {

	WebDriver driver;
	private Elementutils utils;
	
	public Footerlinkspage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	 By Footerlink = By.xpath("//footer[@class=\"border-t border-grey-outline/60 bg-grey-light mt-8 sm:mt-12\"]");
	
	
	
	
}
