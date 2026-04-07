package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

import Base.BasePage;

public class DashBoardPage extends BasePage {

    public DashBoardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // 🔹 Update locators based on UI
    @FindBy(xpath = "//button[@onclick=\"sideBarNavHeader()\"]")
    WebElement dashboardHeader;

  

    // ✅ Validation methods
    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    
}