package utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility{
public static int EXPLICITWAIT = 5;
	public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}


public void waituntillandElement (WebDriver driver, ExpectedCondition<?>[] element) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.and(element));
}
public void waituntillElementSelectionsStateToBe (WebDriver driver, WebElement element) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.elementSelectionStateToBe(element, false));
}
public void waituntillpresenceOfNestedElementLocatedBy (WebDriver driver, WebElement element) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(element, null));
}
public void waituntillvisibilityOfAllElementsLocatedBy (WebDriver driver, WebElement element) {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy((By) element));
}
}