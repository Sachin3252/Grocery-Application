package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constance.Constant;
import mainproject.Base;
import pages.HomePage;
import pages.LoginPage;
import utility.ExelUtility;

public class HomeTest extends Base {
HomePage home;
@Test (priority = 1, description ="user trying to logout",groups = {"smoke"})
public void verifyWhetherLogoutSucessfully() throws IOException {
	String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
	String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
	LoginPage log = new LoginPage(driver);
	log.enterUserNameField(username).eneterPassWordField(password);
	home=log.clickLoginButton();
	home.adminclick();
	log=home.logoutclick();
	String actual = "7rmart supermarket";
	String expected = log.loginConfirmation();
	Assert.assertEquals(actual, expected,Constant.Logouterrormessage);

	
	
	
}

}
