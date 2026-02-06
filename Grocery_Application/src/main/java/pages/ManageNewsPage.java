package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageNewsPage {
	public WebDriver driver;
	public ManageNewsPage (WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);

	}
	 @FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") private WebElement newbutton;
     @FindBy(id="news") private WebElement news;
     @FindBy(xpath="//button[@type='submit']") private WebElement savebutton;
     @FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") private WebElement searchbutton;
     @FindBy(xpath="//input[@class='form-control']") private WebElement newstitle;
     @FindBy(xpath="//button[@class='btn btn-danger btn-fix']")private WebElement searchkey;
     @FindBy(xpath="//a[@class='btn btn-rounded btn-warning']") private WebElement resetbutton;
     @FindBy(className="close") private WebElement closebutton;
     @FindBy(xpath="//h4[text()='Manage News']") private WebElement managenewsbutton;

     
public ManageNewsPage clicknewbutton() {
	//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	   //wait.until(ExpectedConditions.elementToBeClickable(newbutton));
	   newbutton.click();
	   return this;

}
public ManageNewsPage enternewsinnewsfield(String newsvalue) {
news.sendKeys(newsvalue);
return this;
	
}
public ManageNewsPage clicksavebutton() {
savebutton.click();
return this;
}
public ManageNewsPage clicksearchbutton() {
searchbutton.click();
return this;

}
public ManageNewsPage enternewsheading(String newsheading) {
newstitle.sendKeys(newsheading);
return this;

}
public ManageNewsPage searchkey() {
searchkey.click();
return this;
}
public ManageNewsPage resetbutton() {
resetbutton.click();
return this;
}
public boolean closebutton() {
	return closebutton.isDisplayed();

}
public String managenewsbutton() {
	return managenewsbutton.getText();
	
}
}