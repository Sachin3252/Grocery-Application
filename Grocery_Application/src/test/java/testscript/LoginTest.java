package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constance.Constant;
import mainproject.Base;
import pages.HomePage;
import pages.LoginPage;
import utility.ExelUtility;

public class LoginTest extends Base {
	HomePage home;
	@Test (priority = 1, description ="user trying to login with valid credentials",groups = {"smoke"})
	public void verifyUserLoginWithValidCredentials() throws IOException {
	String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
	String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
	LoginPage log = new LoginPage(driver);
	log.enterUserNameField(username).eneterPassWordField(password);
	home=log.clickLoginButton();
	boolean dashboard = log.isDashboardDisplayed();
	Assert.assertTrue(dashboard,Constant.Validcredentialerror);
	





	}
	@Test (priority = 2, description ="user trying to login with invalid credentials",retryAnalyzer = retry.Retry.class)
	public void verifyUserLoginWithInValidCredentials() throws IOException {
		String username = ExelUtility.getStringData(1, 0, "LOGINSHEET");
		String password = ExelUtility.getStringData(1, 1, "LOGINSHEET");
		LoginPage log = new LoginPage(driver);
		log.enterUserNameField(username).eneterPassWordField(password).clickLoginButton();
		String expected = "7rmart supermarket";
		String actual = log.loginConfirmation();
		Assert.assertEquals(actual, expected,"user is able to login with invalid credentions");

	}
	@Test (priority = 3, description ="user trying to login with invalid user id and valid password",groups = {"smoke"})
	public void verifyUserLoginWithInValidIdValidPassword() throws IOException {
		String username = ExelUtility.getStringData(2, 0, "LOGINSHEET");
		String password = ExelUtility.getStringData(2, 1, "LOGINSHEET");
		LoginPage log = new LoginPage(driver);
		log.enterUserNameField(username).eneterPassWordField(password).clickLoginButton();
		String expected = "7rmart supermarket";
		String actual = log.loginConfirmation();
		Assert.assertEquals(actual, expected,"user is able to login with invalid userid");


	}
	@Test (priority = 4, description ="user trying to login with valid user id and invalid password",groups = {"smoke"},dataProvider = "loginProvider")
	public void verifyUserLoginWithValidIdInValidPassword(String username, String password) throws IOException {
		//String username = ExelUtility.getStringData(3, 0, "LOGINSHEET");
		//String password = ExelUtility.getStringData(3, 1, "LOGINSHEET");
		LoginPage log = new LoginPage(driver);
		log.enterUserNameField(username).eneterPassWordField(password).clickLoginButton();
		String expected = "7rmart supermarket";
		String actual = log.loginConfirmation();
		Assert.assertEquals(actual, expected,"user is able to login with invalid password");



	}
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

	return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	};
	}


}
