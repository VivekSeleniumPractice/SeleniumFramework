package Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptHelper {

	protected WebDriver driver;

	public JavaScriptHelper(WebDriver driver) {
		this.driver = driver;
	}

	public void ScrollIntoViewPage(WebElement scrollElement) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollElement);

	}
	
	public void ZoomOut(double ZoomLevel) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='" +ZoomLevel + "'");

	}

}
