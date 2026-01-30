package model;

import org.openqa.selenium.WebDriver;

public class BaseModel {
  // Instance Variable- Will be accessed by other packages
	WebDriver driver;
  // Create Constructor- Will allow to be accessed from other packages
	public BaseModel(WebDriver d) {
		driver = d;
	}
	
}
