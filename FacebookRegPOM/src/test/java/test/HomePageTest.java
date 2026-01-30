package test;

import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

	@Test
	public void homePageTest() {
		// Call getHomePage from BaseTest
		getHomePage();
		homepage.clickOnCreateNewAccountBtn();
	}
}
