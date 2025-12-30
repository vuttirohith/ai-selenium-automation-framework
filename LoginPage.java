package pages;

import ai.SelfHealingDriver;
import org.openqa.selenium.*;

public class LoginPage {

    WebDriver driver;
    SelfHealingDriver aiDriver;

    By username = By.name("username");
    By usernameAlt = By.xpath("//input[@placeholder='Username']");

    By password = By.name("password");
    By passwordAlt = By.xpath("//input[@type='password']");

    By loginBtn = By.xpath("//button[@type='submit']");
    By loginBtnAlt = By.xpath("//button[contains(@class,'orangehrm-login-button')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        aiDriver = new SelfHealingDriver(driver);
    }

    public void login(String user, String pass) {
        aiDriver.findElement(username, usernameAlt).sendKeys(user);
        aiDriver.findElement(password, passwordAlt).sendKeys(pass);
        aiDriver.findElement(loginBtn, loginBtnAlt).click();
    }
}
