package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import Drivefactory.driveFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.ConfigReader;

 
public class Hooks {
	 private WebDriver driver;

		@Before
		public void setUp() {

			String browser = System.getProperty("browser", ConfigReader.getValue("browser"));

			String url = System.getProperty("qaurl", ConfigReader.getValue("qaurl"));

			driveFactory.initializeBrowser(browser);
			driveFactory.getDriver().get(url);
		}

	    @After
		public void tearDown(Scenario scenario) {

			// driver = driveFactory.getDriver();
			 
			try {
				 driver = driveFactory.getDriver();
				 
				if (scenario.isFailed() && driver != null) {

					// Capture screenshot
					byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

//	    				Attach the screenshot to html reprt
					scenario.attach(screenshot, "image/png", "Failure Screenshot");

		
				}

			} catch (Exception e) {
				System.err.println("Failed to capture or attach screenshot: " + e.getMessage());
			} finally {
				// Always quit driver after attaching screenshot
				driveFactory.quitDriver();
			}
		}

		
}