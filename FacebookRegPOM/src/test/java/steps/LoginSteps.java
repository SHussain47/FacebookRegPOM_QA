package steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.CreateNewAccountPage;
import page.HomePage;

public class LoginSteps {
	
	WebDriver driver;
	HomePage homepage; 
	CreateNewAccountPage createnewaccountpage;
	
	@Given("I load up Facebook {string} page.")
	public void i_load_up_facebook_page(String url) {
		System.setProperty("webdriver.chrome.driver", "driver/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		
		homepage = new HomePage(driver);
		homepage.clickOnCreateNewAccountBtn();
	}

	@When("I input {string} firstname.")
	public void i_input_firstname(String firstname) throws InterruptedException {
		createnewaccountpage = new CreateNewAccountPage(driver);
	    createnewaccountpage.enterFirstName(firstname);
	}

	@When("I input {string} lastname.")
	public void i_input_lastname(String lastname) {
	    createnewaccountpage.enterLastName(lastname);
	}

	@When("I input {string} email.")
	public void i_input_email(String email) {
	    createnewaccountpage.enterEmail(email);
	}
	
	@When("I confirm {string} email.")
	public void I_confirm_email(String email) {
	    createnewaccountpage.reenterEmail(email);
	}

	@When("I input {string} password.")
	public void i_input_password(String password) {
	    createnewaccountpage.enterPassword(password);
	}

	@When("I select {string} month.")
	public void i_select_month(String birthMonth) {
	    createnewaccountpage.enterDOBMonth(birthMonth);
	}

	@When("I select {string} day.")
	public void i_select_day(String birthDay) {
	    createnewaccountpage.enterDOBDay(birthDay);
	}

	@When("I select {string} year.")
	public void i_select_year(String birthYear) {
	    createnewaccountpage.enterDOBYear(birthYear);
	}

	@When("I select {string} gender.")
	public void i_select_gender(String gender) {
	    createnewaccountpage.enterGender(gender, "N/A");
	}
	
	@When("I click sign up.")
	public void i_click_sign_up() {
	    createnewaccountpage.clickSignUp();
	}

	@Then("I verify <success> login.")
	public void i_verify_success_login(String result) {
	    
	}
	
}
