package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;

import page.CreateNewAccountPage;
import page.HomePage;

public class BaseTest {
  // Global Elements
	static WebDriver driver;
	static HomePage homepage; // Make HomePage static to create Method
	static CreateNewAccountPage createnewaccountpage;
  // Initialise the driver - load up browser
	@BeforeSuite
	public void setUp() {
		System.setProperty("webdriver.chrome.driver", "driver/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("http://www.facebook.com");
	}

  // Create Method here for HomePage to access in HomePageTest
	public void getHomePage() {
		// Create Object
		homepage = new HomePage(driver);
	}
	
	public void getCreateNewAccountPage() {
		createnewaccountpage = new CreateNewAccountPage(driver);
	}

}
