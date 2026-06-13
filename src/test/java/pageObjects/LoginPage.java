package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;
	
	By userName = By.id("user-name");
	By password = By.id("password");
	By loginBtn = By.id("login-button");
	By errorMsg = By.cssSelector("h3");
	By menuBtn = By.id("react-burger-menu-btn");
	By logoutBtn = By.id("logout_sidebar_link");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUserName(String user) {
		driver.findElement(userName).sendKeys(user);
	}
	
	public void enterPassword(String pw) {
		driver.findElement(password).sendKeys(pw);
	}
	
	public void clickLogin() {
		driver.findElement(loginBtn).click();
	}
	
	public void loginToAppliation(String user, String pw) {
		enterUserName(user);
		enterPassword(pw);
		clickLogin();
	}
	
	public void logoutApplication() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    // Step 1: Click menu button
	    driver.findElement(menuBtn).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));
	    driver.findElement(logoutBtn).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn));
	}
	
	public String getErrorMsg() {
		return driver.findElement(errorMsg).getText();
	}
	
	public boolean isUsernameDisplayed() {
		return driver.findElement(userName).isDisplayed();
	}
	
	public boolean isPasswordDisplayed() {
		return driver.findElement(password).isDisplayed();
	}
	
	public boolean isLoginBtnEnabled() {
		return driver.findElement(loginBtn).isEnabled();
	}
	

}
