package model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CreateNewAccountModel extends BaseModel {
	public CreateNewAccountModel(WebDriver d) {
		super(d);
	}

	public WebElement getFirstNameTxtBox() {
		WebElement firstNameTxt = driver.findElement(By.xpath("//input[@name='firstname']"));
		return firstNameTxt;
	}

	public WebElement getLastNameTxtBox() {
		WebElement lastNameTxt = driver.findElement(By.xpath("//input[@name='lastname']"));
		return lastNameTxt;
	}

	public WebElement getEmailTxtBox() {
		WebElement emailTxt = driver.findElement(By.xpath("//input[@name='reg_email__']"));
		return emailTxt;
	}

	public WebElement getReEmailTxtBox() {
		WebElement reemailTxt = driver.findElement(By.xpath("//input[@name='reg_email_confirmation__']"));
		return reemailTxt;
	}

	public WebElement getPasswordTxtBox() {
		WebElement passwordTxt = driver.findElement(By.xpath("//input[@name='reg_passwd__']"));
		return passwordTxt;
	}

	public WebElement getDOBMonthDropBox() {
		WebElement dobMonthBox = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		return dobMonthBox;
	}

	public WebElement getDOBDayDropBox() {
		WebElement dobDayBox = driver.findElement(By.xpath("//select[@name='birthday_day']"));
		return dobDayBox;
	}

	public WebElement getDOBYearDropBox() {
		WebElement dobDayBox = driver.findElement(By.xpath("//select[@name='birthday_year']"));
		return dobDayBox;
	}

	public WebElement getGenderF() {
		WebElement genderF = driver.findElement(By.xpath("//label[contains(text(),'Female')]"));
		return genderF;
	}

	public WebElement getGenderM() {
		WebElement genderM = driver.findElement(By.xpath("//label[contains(text(),'Male')]"));
		return genderM;
	}

	public WebElement getGenderX() {
		WebElement genderX = driver.findElement(By.xpath("//label[contains(text(),'Custom')]"));
		return genderX;
	}
	
	public WebElement getGender(String gender) {
		String path = "//label[contains(text(),'"+ gender +"')]"; 
		WebElement genderX = driver.findElement(By.xpath(path));
		return genderX;
	}

	
	public WebElement getPronoun() {
		WebElement pronoun = driver.findElement(By.xpath("//select[@name='preferred_pronoun']"));
		return pronoun;
	}

	public WebElement getCustomGender() {
		WebElement cusGender = driver.findElement(By.xpath("//input[@name='custom_gender']"));
		return cusGender;
	}
	
	public WebElement getSignUpBtn() {
		WebElement signUpBtn = driver.findElement(By.xpath("//div[@class= '_1lch']/child::button"));
		return signUpBtn;
	}

}
