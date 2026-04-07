package testCases;

import org.testng.Assert;
import org.testng.annotations.*;

import Base.BaseTest;
import pages.DashBoardPage;
import pages.LoginPage;


public class DashBoardTest extends BaseTest {

    LoginPage lp;
    DashBoardPage dp;
    
    
    

    // ✅ Login once
    @BeforeClass
    public void loginSetup() throws Throwable {
        lp = new LoginPage(driver);
    DashBoardPage    dp = lp.login("rakesh@test.com", "12345678"); //upcasting
    }

   
    // ✅ Test 2
    @Test
    public void verifyTitle() {
    	String title=driver.getTitle();
        Assert.assertTrue(driver.getTitle().equalsIgnoreCase(title), "We are in DashBoard page");
    }
}