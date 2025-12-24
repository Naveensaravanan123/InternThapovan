package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By txt_username = By.xpath("//input[@name=\"username\"]");
	By txt_password = By.xpath("//input[@name=\"password\"]");
	By btn_Login = By.xpath("//button[text()=\" Login \"]");
	By error_msg = By.xpath("//p[text()=\"Invalid credentials\"]");
	By link_forgot_password = By.xpath("//p[text()=\"Forgot your password? \"]");
	
	public void Enter_Username(String uname) {
		driver.findElement(txt_username).sendKeys(uname);
	}
	public void Enter_password(String pass) {
		driver.findElement(txt_password).sendKeys(pass);
	}
	public void Click_Login_btn() {
		driver.findElement(btn_Login).click();
	}
	public String Get_Error_Message() {
		return driver.findElement(error_msg).getText();
	}
	public void Click_Forgot_password_link() {
		driver.findElement(link_forgot_password).click();
	}

}
