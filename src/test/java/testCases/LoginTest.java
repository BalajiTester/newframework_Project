package testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;
import dev.failsafe.internal.util.Assert;
import pages.DashBoardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	public LoginPage lp;
	public DashBoardPage dp ;
	 
	 @Test(dataProvider = "loginData")
	public void loginTest(String username, String password) throws Throwable {
		 lp=new LoginPage(driver);
		 DashBoardPage dp = lp.login(username, password);
		 if(username.equals("rakesh@test.com") && password.equals("12345678")) {
		        // ✅ Valid case
		       System.out.println(driver.getTitle());  //
		    } else {
		        // ❌ Invalid case
		        System.out.println("error message shown");
		    }
	}

	 @DataProvider(name = "loginData")
	 public Object[][] getLoginData() {
	     return new Object[][] {
	         {"rakesh@test.com", "123456"},   // valid
	         {"wrong@test.com", "wrong123"},  // invalid
	         {"", "123456"},                  // empty username
	         {"wrong@test.com",""}    ,                      // empty username , empty password
	         {"rakesh@test.com", "12345678"}          // empty password
	     };
	 }
}
