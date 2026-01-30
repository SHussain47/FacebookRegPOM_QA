package test;

import java.io.IOException;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.ExcelReader;

public class CreateNewAccountPageTest extends BaseTest {

	@BeforeSuite
	public void clickCreateNewAccountBtn() {
		// First need to open home page
		getHomePage();
		homepage.clickOnCreateNewAccountBtn();
	}

	@Test(dataProvider = "FBRegData")
	public void createnewaccountpageTest(String firstName, String lastName, String eMail, String passWord,
			String birthMonth, String birthDay, String birthYear, String gender, String pronoun)
			throws InterruptedException {
		// Enter the information
		getCreateNewAccountPage();
		createnewaccountpage.enterFirstName(firstName);
		createnewaccountpage.enterLastName(lastName);
		createnewaccountpage.enterEmail(eMail);
		createnewaccountpage.reenterEmail(eMail);
		createnewaccountpage.enterPassword(passWord);
		createnewaccountpage.enterDOBMonth(birthMonth);
		createnewaccountpage.enterDOBDay(birthDay);
		createnewaccountpage.enterDOBYear(birthYear);
		createnewaccountpage.enterGender(gender, pronoun);
		createnewaccountpage.typeGender(gender);
	}

	@DataProvider(name = "FBRegData")
	public Object[][] getData() throws IOException {
		Object[][] x;
		String filename = "data/FacebookRegData.xls";
		String sheetname = "Facebook Registration";
		ExcelReader eReader = new ExcelReader(filename, sheetname);
		x = eReader.excelToArray();
		return x;
	}
}
