package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
public WebDriver driver;
public HomePage (WebDriver driver) {
this.driver = driver;
PageFactory.initElements(driver, this);

}
@FindBy(xpath="//a[@class='nav-link'and@data-toggle='dropdown']")private WebElement admin;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout'and@class='dropdown-item']")private WebElement logoutbutton;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin'and@class=\"small-box-footer\"]")private WebElement moreinfobutton;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news'and@class='active nav-link']")private WebElement moreinfobutton1;
public HomePage adminclick() {
admin.click();
return this;


}
public LoginPage logoutclick() {
logoutbutton.click();
return new LoginPage(driver);
}

public AdminUsersPage moreinfoclick() {
moreinfobutton.click();
return new  AdminUsersPage(driver);
	
}

public ManageNewsPage moreinfoclick1() {
moreinfobutton1.click();
return new ManageNewsPage(driver);
	
}
}
