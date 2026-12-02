package pages;

import java.time.Duration;
import java.util.jar.Attributes.Name;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;

import base.Baseclass;

public class page extends Baseclass {

	
	//WebDriver driver; 
	WebDriverWait wait;

	public page() {
		//this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	@FindBy(xpath = "(//div[text()='Infoez'])[1]")
	public WebElement Homepage;
	
	@FindBy(xpath = "(//button[text()='Sign in'])[1]")
	public WebElement signinBtn;
	
	@FindBy(id = "email" )
	public WebElement Email;
	
	public void enterUsername(String username) {
		//Email = email;
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys(username);
		System.out.println("Entered Username : " + username);
		
	}

	@FindBy(id = "password")
	public WebElement Password;
	
	
	public void enterPassword(String password) {
	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		pass.clear();
		pass.sendKeys(password);
		
	}
	
	public void clickSignIn() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Signin));
		Signin.click();
	}
	
	public String validUsername = "customer@infoez.com";
	public String validPassword = "Customer@123";
	
	public void enterValidCredential() {
		Email.clear();
		Email.sendKeys(validUsername);
		
		Password.clear();
		Password.sendKeys(validPassword);
	}
	
	public void validLogin() {
		enterValidCredential();
		Signin.clear();
	}
		
	

	@FindBy(xpath = "(//button[text()='Sign in'])[2]")
	public WebElement Signin;
	
	@FindBy(xpath = "//a[@data-testid='brand-link']")
	public WebElement Homepage1;
	
	@FindBy(xpath = "//li[@data-type='success']")
	public WebElement Welcomeback;
	
	@FindBy(xpath = "//a[text()='Explore']")
	public WebElement Explore;
	 
	@FindBy(xpath = "//div[text()='Explore']")
	public WebElement Explorecnfrm;
	
	public WebElement getExplorecnfrm() {
		return Explorecnfrm;
	}

	public String setExplorecnfrm(WebElement explorecnfrm) {
		Explorecnfrm = explorecnfrm;
		JavascriptExecutor js = (JavascriptExecutor)driver;
		return(String) js.executeScript("return arguments[0].validationMessage;", getExplorecnfrm());
	}

	@FindBy(xpath = "//a[text()='Near me']")
	public WebElement Nearme;
	
	@FindBy(xpath = "//div[text()='Nearby']")
	public WebElement NearBycnfrm;
	
	@FindBy(xpath = "(//a[text()='How it works'])[2]")
	public WebElement Howitswork;
	
	@FindBy(xpath = "//h1[text()='How Infoez works']")
	public WebElement HowInfoezwork;
	
	@FindBy(xpath = "(//a[text()='Pricing'])[1]")
	public WebElement Pricing;
	
	@FindBy(xpath = "//div[text()='Pricing']")
	public WebElement Pricingcnfrm;
	
	@FindBy(xpath = "//input[@data-testid='search-query-input']")
	public WebElement Searchbox;
	
	public void enterBusinessname(String Businessname) {
		driver.findElement(By.xpath("//input[@data-testid='search-query-input']")).sendKeys(Businessname);
	}
	
	@FindBy(xpath ="//input[@data-testid='search-location-input']")
	public WebElement LocationSearchbox;
	
	public void enterBusinesslocation(String Location) {
		driver.findElement(By.xpath("//input[@data-testid='search-location-input']")).sendKeys(Location);
	}
	
	@FindBy(xpath = "//button[text()='Search']")
	public WebElement Searchbutton;
	
	@FindBy(xpath = "//h3[text()='No businesses found']")
	public WebElement Searchfail;
	
	@FindBy(xpath = "(//button[@role='combobox'])[1]")
	public WebElement Category;
	
	@FindBy(xpath = "//span[text()='Restaurants']")
	public WebElement categoryname;
	
	@FindBy(xpath = "(//button[@role='combobox'])[2]")
	public WebElement sortby;
	
	@FindBy(xpath = "//span[text()='Top rated']")
	public WebElement sortbyRated;
	
	@FindBy(xpath = "(//button[@role='combobox'])[3]")
	public WebElement minrating;
	
	@FindBy(xpath = "//span[text()='4.0+']")
	public WebElement minratingValue;
	
	@FindBy(xpath = "//input[@data-testid='filter-verified']" )
	public WebElement Verifiedonly;
	
	@FindBy(xpath = "(//h3[text()='Kiaq Technology'])[1]")
	public WebElement Businesscard;
	
	@FindBy(xpath = "//p[text()='Software Company']")
	public WebElement Businesscardcnfrm;
	
	@FindBy(xpath = "//button[@data-testid=\"open-enquiry-btn\"]")
	public WebElement Sendenquiryoption;
	
	@FindBy(xpath = "//input[@data-testid='enquiry-name']")
	public WebElement SendenquiryName;
	
	@FindBy(xpath = "//input[@data-testid='enquiry-email']")
	public WebElement SendenquiryEmail;
	
	@FindBy(xpath = "//input[@data-testid='enquiry-phone']")
	public WebElement Sendenquiryphone;
	
	@FindBy(xpath = "//textarea[@data-testid='enquiry-message']")
	public WebElement Sendenquirymsg;
	
	@FindBy(xpath = "//button[text()='Send enquiry']")
	public WebElement Sendenquirybutton;
	
	@FindBy(xpath = "//div[text()='Enquiry sent — the business will reach out shortly']")
	public WebElement SendenequirySuccessmsg;
	
	@FindBy(xpath = "//button[@data-testid='favorite-toggle-btn-d624201a-37bf-4b30-8a2f-f96557fcbdbb']")
	public WebElement save;
	
	@FindBy(xpath = "//button[@data-testid='claim-business-btn']")
	public WebElement claims;
	
	@FindBy(xpath = "//textarea[@data-testid='claim-reason']")
	public WebElement claimsreason;
	
	@FindBy(xpath = "//input[@data-testid='claim-proof']")
	public WebElement claimsproof;
	
	@FindBy(xpath = "//button[text()='Submit claim']")
	public WebElement claimssubmit;
	
	@FindBy(xpath = "//span[text()='Close']")
	public WebElement closebutton;
	
	@FindBy(xpath = "(//button[@type='button'])[8]")
	public WebElement Reviewbutton;
	
	@FindBy(xpath = "//div[@data-testid='review-star-rating']")
	public WebElement Reviewrating;
	
	@FindBy(xpath = "//textarea[@data-testid='review-comment']")
	public WebElement Reviewcomment;
	
	@FindBy(xpath = "//button[text()='Post review']")
	public WebElement Reviewpostbutton;
	
	@FindBy(xpath = "//button[@data-testid='tab-about']")
	public WebElement About;
	
	@FindBy(xpath = "//button[@data-testid='tab-services']")
	public WebElement Services;
	
	@FindBy(xpath = "//button[text()='Use my location']")
	public WebElement Usemylocation;
	
	@FindBy(xpath = "//a[text()='Start exploring']")
	public WebElement Startexploring;
	
	@FindBy(xpath = "//a[text()='List your business']")
	public WebElement ListyourBusiness;
	
	@FindBy(xpath = "//button[@data-testid='role-business']")
	public WebElement Rolebutton;
	
	@FindBy(xpath = "//input[@data-testid='register-name']")
	public WebElement BusinessReg;
	
	@FindBy(xpath = "//input[@data-testid='register-email']")
	public WebElement BusinessRegEmail;
	
	@FindBy(xpath = "//input[@data-testid='register-phone']")
	public WebElement BusinessRegPhn;
	
	@FindBy(xpath = "//input[@data-testid='register-password']")
	public WebElement BusinessRegPW;
	
	@FindBy(xpath = "//button[text()='Create account']")
	public WebElement BusinessRegCreate;
	
	@FindBy(xpath = "(//button[text()='Choose plan'])[2]")
	public WebElement Chooseplan;
	
	@FindBy(xpath = "//button[@data-testid='user-menu-btn']")
	public WebElement Usermenu;
	
	@FindBy(xpath = "//div[@data-testid='menu-profile']")
	public WebElement Profile;
	
	@FindBy(xpath = "//input[@data-testid='profile-name']")
	public WebElement Profilename;
	
	@FindBy(xpath = "//input[@data-testid='profile-phone']")
	public WebElement Profilephone;
	
	@FindBy(xpath = "//input[@data-testid='profile-avatar']")
	public WebElement ProfileURL;
	
	@FindBy(xpath = "//button[@data-testid='profile-save-btn']")
	public WebElement Profilesavebtn;
	
	@FindBy(xpath = "//div[@data-testid=\"menu-reviews\"]")
	public WebElement Myreviews;
	
	@FindBy(xpath = "//button[@data-testid='delete-review-433f8e81-9039-4b0e-b7ab-c92dcb85b6a2']")
	public WebElement Reviewsdeletebuton;
	
	@FindBy(xpath = "//div[@data-testid='menu-enquiries']")
	public WebElement MyEnquiries;
	
	@FindBy(xpath = "//div[@data-testid='menu-notifications']")
	public WebElement Notifications;
	
	@FindBy(xpath = "//div[@data-testid=\"menu-favorites\"]")
	public WebElement favorite;
	
	
	 public WebElement getEmail() {
	        return Email;
	    }
	 
     public WebElement getPassword() {
	        return Password;
	    }

     public WebElement getSigninButton() {
	        return Signin;
     }
     
     public WebElement getExplore() {
    	 return Explore;
     }
     
     public WebElement getNearme() {
    	 return Nearme;
     }
    
     public WebElement getHowitsworks() {
    	 return Howitswork;
     }
     
     public WebElement getPricing() {
    	 return Pricing;
     }
     
     public WebElement getSearchbox() {
    	 return Searchbox;
     }
     
     public WebElement getSearchbox1() {
    	 return LocationSearchbox;
     } 
     
     public WebElement getSearchbutton() {
    	 return Searchbutton;
     }
     
     public WebElement getCategory() {
    	 return Category;
     }
     
     public WebElement getSortby() {
    	 return sortby;
     }
     
     public WebElement getMinrating() {
    	 return minrating;	 
     }
     
     public WebElement getBusinesscard() {
    	 return Businesscard;
     }
     
     public WebElement getSendenquiry() {
    	 return Sendenquiryoption;
     }
     
     public WebElement getSendenquiryName() {
    	 return SendenquiryName;
     }
     
     public WebElement getSendenquiryEmail() {
    	 return SendenquiryEmail;
     }
     
     public WebElement getSendenquiryphone() {
    	 return Sendenquiryphone;
     }
     
     public WebElement getSendenquiryMsg() {
    	 return Sendenquirymsg;
     }
     
     public WebElement getSendenquirybutton() {
    	 return Sendenquirybutton;	 
     }
     
     public void enterName(String Name) {
    	 SendenquiryName.clear();
    	 SendenquiryName.sendKeys(Name);	
	}
     
     public void enterEmail(String Email) {
    	 SendenquiryEmail.clear();
    	 SendenquiryEmail.sendKeys(Email);
	}
     
     public void enterPhone(String Phone) {
    	 Sendenquiryphone.clear();
    	 Sendenquiryphone.sendKeys(Phone);
	}
     
     public void enterMessage(String Message) {
    	 Sendenquirymsg.clear();
    	 Sendenquirymsg.sendKeys(Message);
     }
     
     public void clickSendenquiry() {
    	  Sendenquirybutton.click();
	}
     
     public void verifyEnquiryResult(String Results) {
		switch(Results) {
		case"InValid":
			Assert.assertEquals("Enquiry sent — the business will reach out shortly" , SendenequirySuccessmsg.isDisplayed() );
		break;
		
		case"Valid":
			Assert.assertEquals("Enquiry sent — the business will reach out shortly" ,SendenequirySuccessmsg.isDisplayed());
		break;
		
		default:
			Assert.fail("Invalid result");
		}
	}
     
     public void clickExplore() {
         wait.until(ExpectedConditions.elementToBeClickable(Explore)).click();
     }
     
     public void clickNearme() {
         wait.until(ExpectedConditions.elementToBeClickable(Nearme)).click();     
     }
     
     public void clickHowitsworks() {
         wait.until(ExpectedConditions.elementToBeClickable(Howitswork)).click();
     }
     public void clickPricing() {
         wait.until(ExpectedConditions.elementToBeClickable(Pricing)).click();    
     }
      
     public boolean isHomePageDisplayed(){

          return Signin.isDisplayed();
     }
     
     public boolean isLoginErrorDisplayed() {
		 return driver.findElement(By.xpath("//div[text()='Invalid credentials']")).isDisplayed();
    	 
     }
     
     public boolean isSendenquiryDisplayed() {
    	 return SendenequirySuccessmsg.isDisplayed();
		
	}
}