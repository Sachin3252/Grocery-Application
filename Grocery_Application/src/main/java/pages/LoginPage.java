package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class LoginPage {
	public WebDriver driver;
	public LoginPage (WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);


		
	}
	WaitUtility wait = new WaitUtility();

	
	@FindBy(xpath="//input[@type='text']") private WebElement user;
	@FindBy(xpath="//input[@type='password']") private WebElement pass;
	@FindBy(xpath="//button[@type='submit']")private WebElement log;
	@FindBy(xpath="//p[text()='Dashboard']")private WebElement dashboard;
	@FindBy(xpath="//b[text()='7rmart supermarket']")private WebElement supermarket;

	public LoginPage  enterUserNameField(String username ) {
	user.sendKeys(username);
	return this;
	}
	public LoginPage eneterPassWordField(String password) {
	pass.sendKeys(password);
	return this;
	}
	
	public HomePage clickLoginButton() {
	wait.waitUntilElementToBeClickable(driver, log);
	log.click();
	return new HomePage(driver);
	}
	public boolean isDashboardDisplayed() {
	return dashboard.isDisplayed();
	
	}
	public String loginConfirmation() {
	return supermarket.getText();
		
	}

}
