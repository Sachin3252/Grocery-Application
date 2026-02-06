package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constance.Constant;
import mainproject.Base;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utility.ExelUtility;

public class ManageNewsTest extends Base  {
HomePage home;
ManageNewsPage newspage;
@Test  (description="user is trying to add news")
public void verifyWhetherUserCanAddNewnews () throws IOException {
String newsheading = ExelUtility.getStringData(0, 0, "MANAGENEWS");
String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
LoginPage log = new LoginPage(driver);
log.enterUserNameField(username).eneterPassWordField(password);
home=log.clickLoginButton();
newspage=home.moreinfoclick1();

newspage.clicknewbutton().enternewsinnewsfield(newsheading).clicksavebutton();
Boolean result = newspage.closebutton();
Assert.assertTrue(result,Constant.addnewnews);
}

@Test (description="user is trying to search the details")
public void verifyWhetherUserCanSearchDetails () throws IOException {
	String news = ExelUtility.getStringData(0, 0, "NEWSHEAD");
	String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
	String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
	LoginPage log = new LoginPage(driver);
	log.enterUserNameField(username).eneterPassWordField(password);
	home=log.clickLoginButton();
	newspage=home.moreinfoclick1();
	
	newspage.clicksearchbutton().enternewsheading(news).searchkey();
	String actual = "Manage News";
	String expected = newspage.managenewsbutton();
	Assert.assertEquals(expected,actual,Constant.searchdetails);
	

	

}
@Test (description="user is trying to reset the details")
public void verifyWhetherUserCanResetTheDetails() throws IOException {
	String username = ExelUtility.getStringData(0, 0, "LOGINSHEET");
	String password = ExelUtility.getStringData(0, 1, "LOGINSHEET");
	LoginPage log = new LoginPage(driver);
	log.enterUserNameField(username).eneterPassWordField(password);
	home=log.clickLoginButton();
	newspage=home.moreinfoclick1();
	
	newspage.resetbutton();
	String actual = "Manage News";
	String expected = newspage.managenewsbutton();
	Assert.assertEquals(expected,actual,Constant.searchdetails);

}
}
