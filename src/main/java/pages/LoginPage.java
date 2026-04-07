package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

import Base.BasePage;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "username")
    WebElement userName;

    @FindBy(id="pass")
    WebElement password;

    @FindBy(id="loginButton")
    WebElement loginBtn;

    public DashBoardPage login(String user, String pass) throws Throwable {
    	userName.sendKeys(user);
    	Thread.sleep(2000);
    	password.sendKeys(pass);
    	Thread.sleep(2000);
        click(loginBtn);
        Thread.sleep(5000);
        return new DashBoardPage(driver);
    }
}