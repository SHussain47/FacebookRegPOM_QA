package model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomeModel extends BaseModel{
  // Extended so child class also has to have constructor 
	public HomeModel(WebDriver d) {
		super(d); // d = driver
	}
	
  // VARIABLE : Create a Method for 'Create Account Button'
	public WebElement getCreateAccountBtn() {
		WebElement btn = driver.findElement(By.xpath("//*[text()='Create new account']"));
		return btn;
	}

}
