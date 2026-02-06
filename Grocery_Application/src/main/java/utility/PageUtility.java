package utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	public void selectDragDropWithValue(WebElement element, String value) {
		Select object = new Select(element);
		object.selectByValue(value);
	}
	public void selectDragDropWithIndex(WebElement element, int value) {
		Select object = new Select(element);
		object.selectByIndex(value);
	}
	public void selectDragDropWithVisibleText(WebElement element, String value) {
		Select object = new Select(element);
		object.selectByVisibleText(value);
	}
	public void javascriptclick(WebElement element, int value) {
		WebDriver driver = null;
		JavascriptExecutor js = (JavascriptExecutor)driver;// is known as casting
		js.executeScript("arguments[0].click();", element);
	}
	public void javascriptscrolling(WebElement element, int value) {
		WebDriver driver = null;
		JavascriptExecutor js = (JavascriptExecutor)driver;// is known as casting
		js.executeScript("window.scrollBy(0,350)", "");
	}
 

}
