package page;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import model.CreateNewAccountModel;

public class CreateNewAccountPage extends CreateNewAccountModel {
	
	public CreateNewAccountPage(WebDriver d) {
		super(d);
	}

	public void enterFirstName(String name) throws InterruptedException {
		Thread.sleep(2000); // WebDriverWait
		WebElement firstnametxt = getFirstNameTxtBox();
		firstnametxt.clear();
		firstnametxt.sendKeys(name);
	}

	public void enterLastName(String name) {
		WebElement lastnametxt = getLastNameTxtBox();
		lastnametxt.clear();
		lastnametxt.sendKeys(name);
	}

	public void enterEmail(String email) {
		WebElement emailtxt = getEmailTxtBox();
		emailtxt.clear();
		emailtxt.sendKeys(email);
	}

	public void reenterEmail(String email) {
		WebElement reemailtxt = getReEmailTxtBox();
		reemailtxt.clear();
		reemailtxt.sendKeys(email);
	}

	public void enterPassword(String password) {
		WebElement passwordtxt = getPasswordTxtBox();
		passwordtxt.clear();
		passwordtxt.sendKeys(password);
	}

	public void enterDOBMonth(String dobmonth) {
		WebElement dobmonthtxt = getDOBMonthDropBox();
		Select month = new Select(dobmonthtxt);// Create variable for drop-down bc need to cycle through all options
		List<WebElement> monthOptions = month.getOptions();// Create list to hold all drop-down options
		String selectMonth = dobmonth;// Search variable to look for in drop-down options
		for (WebElement i : monthOptions) {
			String item = i.getText();
			if (selectMonth.contains(item)) {
				month.selectByVisibleText(item);
				break;
			}
		}
	}

	public void enterDOBDay(String dobday) {
		WebElement dobdaytxt = getDOBDayDropBox();
		Select day = new Select(dobdaytxt);
		List<WebElement> dayOptions = day.getOptions();
		String selectDay = dobday;
		for (WebElement i : dayOptions) {
			String item = i.getText();
			if (item.equals(selectDay)) {
				day.selectByVisibleText(item);
				break;
			}
		}
	}

	public void enterDOBYear(String dobyear) {
		WebElement dobyeartxt = getDOBYearDropBox();
		Select year = new Select(dobyeartxt);
		List<WebElement> yearOptions = year.getOptions();
		String selectedYear = dobyear;
		for (WebElement i : yearOptions) {
			String item = i.getText();
			if (item.equals(selectedYear)) {
				year.selectByVisibleText(item);
				break;
			}
		}
	}

	public void enterGender(String gender, String pronoun) {
		WebElement genderF = getGenderF();
		WebElement genderM = getGenderM();
		WebElement genderX = getGenderX();
		if (gender.equals("Female")) {
			genderF.click();
		} else if (gender.equals("Male")) {
			genderM.click();
		} else {
			genderX.click();
			WebElement customPronoun = getPronoun();
			Select proNoun = new Select(customPronoun);
			List<WebElement> pronounOptions = proNoun.getOptions();
			String selectPronoun = pronoun;
			for (WebElement i : pronounOptions) {
				String item = i.getText();
				if (item.contains(selectPronoun)) {
					proNoun.selectByVisibleText(item);
				}
			}
			WebElement cGender = getCustomGender();
			cGender.sendKeys(gender);
		}
	}
	
	public void typeGender(String gender) {
		WebElement g = getGender(gender);
		g.click();
	}
	
	public void clickSignUp() {
		WebElement btn = getSignUpBtn();
		btn.click();
	}

}
