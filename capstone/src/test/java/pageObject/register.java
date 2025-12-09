package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class register {
	WebDriver driver;
	public static WebElement web;
    
	public register(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterMail(String mail ) {
		web=driver.findElement(By.id("login-form:email"));
		web.sendKeys(mail);
	}
	
	public void enterPass(String pwd) {
		driver.findElement(By.id("login-form:password")).sendKeys(pwd);
	}
	
	public void clickButton() {
		driver.findElement(By.id("login-form:signup")).click();
	}

}
