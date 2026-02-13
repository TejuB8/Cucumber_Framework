package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.DriverManager;

public class LoginPage{
	
	
	WebDriver driver=DriverManager.getDriver();
	
	private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By dashboardLogo = By.className("app_logo");
    private By errorMessage = By.cssSelector("[data-test='error']");

	
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }
    
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
    public boolean isDashboardDisplayed() {
        return driver.findElement(dashboardLogo).isDisplayed();
    }
	
    public boolean isErrorDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }

}
