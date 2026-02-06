package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminUsersPage {
	public WebDriver driver;
	public AdminUsersPage (WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);

	}
	   @FindBy(xpath="//a[@class='btn btn-rounded btn-danger' and @href='javascript:void(0)']")private WebElement newbutton;
	   @FindBy(xpath="//input[@id='username']")private WebElement adminpageusername;
	   @FindBy(xpath="//input[@id=\"password\"]")private WebElement adminpagepassword;
	   @FindBy(xpath="//select[@id='user_type']")private WebElement adminpageusertype;
	   @FindBy(xpath="//button[@type='submit' and @name='Create']")private WebElement adminpagesavebutton;
	   @FindBy(xpath="//a[@class='btn btn-rounded btn-primary']")private WebElement searchbutton;
	   @FindBy(id="un")private WebElement searchusername;
	   @FindBy(id="ut")private WebElement searchusertype;
	   @FindBy(xpath="//button[@class='btn btn-block-sm btn-danger'and@name='Search']")private WebElement searchbutton1;
	   @FindBy(className="close") private WebElement closebutton;
	   @FindBy(xpath="//h4[text()='Admin Users']") private WebElement admintext;
	   
	   
	   public AdminUsersPage clicknewbutton()
	   {
		   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		   wait.until(ExpectedConditions.elementToBeClickable(newbutton));
		   
		   newbutton.click();
		   return this;
		   
	   }
	   
	   public AdminUsersPage enterUserNameInUsernameField(String usernamevalue)
	   {
		   adminpageusername.sendKeys(usernamevalue);
		   return this;
		   
	   }
	   
	   public AdminUsersPage enterPasswordInPasswordField(String passwordvalue)
	   {
		   adminpagepassword.sendKeys(passwordvalue);
		   return this;
	   }
	   
	   public AdminUsersPage enterUsertypeInUserTypeField()
	   {
		   Select select=new Select(adminpageusertype);
		   
		   select.selectByIndex(2);
		   return this;
		   
		   
	   }
	   
	   public AdminUsersPage clicksavebutton()
	   {
		   adminpagesavebutton.click();
		   return this;
	   }
	   public AdminUsersPage clicksearchbutton() {
		   searchbutton.click();
		   return this;
	   }
	   public AdminUsersPage enterusername(String username) {
		   searchusername.sendKeys(username);
		   return this;
	   }
	   public AdminUsersPage enterusertype() {
		   Select select = new Select(searchusertype);
		   select.selectByVisibleText("Admin");
		   return this;
	   }
	   public AdminUsersPage clicksearchbutton1() {
		  searchbutton1.click();
		  return this;
	   }
	   public boolean isalertdisplayed() {
		   return closebutton.isDisplayed();
	   }
	   public String getadmintext() {
		return admintext.getText() ;
		   
	   }
	   
}

	

