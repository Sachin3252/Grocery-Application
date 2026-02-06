package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constance.Constant;
import mainproject.Base;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utility.ExelUtility;
import utility.RandomDataUtility;

public class AdminUsersTest extends Base {
HomePage home;
AdminUsersPage adminuserspage;
@Test (priority = 1, description ="user trying to add new user",groups = {"smoke"})
public void verifyWhetherUserIsAbleToAddNewUser() throws IOException {
	RandomDataUtility randomdata = new RandomDataUtility();
	String usernamevalue =randomdata.randomusername();
	String passwordvalue = randomdata.randompassword();	
	String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
	String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
	LoginPage log = new LoginPage(driver);
	log.enterUserNameField(username).eneterPassWordField(password);
	home=log.clickLoginButton();
	adminuserspage=home.moreinfoclick();
	
	//String usernamevalue=ExelUtility.getStringData(0, 0, "ADMINUSERS");
	//String passwordvalue=ExelUtility.getStringData(0, 1, "ADMINUSERS");
	
	adminuserspage.clicknewbutton().enterUserNameInUsernameField(usernamevalue).enterPasswordInPasswordField(passwordvalue).enterUsertypeInUserTypeField().clicksavebutton();
	Boolean alertresult = adminuserspage.isalertdisplayed();
	Assert.assertTrue(alertresult,Constant.addnewuser);
	


}
@Test (priority = 2, description ="user trying to search button")
public void verifyWhetherUserIsAbleToUseSearchButton() throws IOException {
	String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
	String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
	LoginPage log = new LoginPage(driver);
	log.enterUserNameField(username).eneterPassWordField(password);
	home=log.clickLoginButton();
	adminuserspage=home.moreinfoclick();
	
	String usernamevalue=ExelUtility.getStringData(0, 0, "ADMINUSERS");
	
	adminuserspage.clicksearchbutton().enterusername(usernamevalue).enterusertype().clicksearchbutton1();
	
	String expected = "Admin Users";
	String actual = adminuserspage.getadmintext();
	Assert.assertEquals(actual, expected, Constant.addnewuser);
	
	
	
}


}
