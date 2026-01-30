package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import model.HomeModel;

public class HomePage extends HomeModel{
  // Parent class has a Constructor so child class also must one
	public HomePage(WebDriver d) {
		super(d);
	}
	
  // METHOD : Use variable from HomeModel to click 'btn'
	public void clickOnCreateNewAccountBtn() {
		WebElement btn = getCreateAccountBtn();
		btn.click();
	}
	
}
