package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;

import Utilities.JavaScriptHelper;

public class HomePage {

	WebDriver driver;
	JavaScriptHelper jsHelper;

	@FindBy(xpath = "//h5[contains(text(), 'Elements')]")
	WebElement ElementCard;

	@FindBy(xpath = "//h5[text()= 'Forms']")
	WebElement FormsCard;

	@FindBy(xpath = "//h5[contains (text(), 'Alerts')]")
	WebElement AlertFrameWindowsCard;

	@FindBy(xpath = "//h5[contains (text(), 'Widgets')]")
	WebElement WidgetsCard;

	@FindBy(xpath = "//h5[contains(text(), 'Interactions')]")
	WebElement InteractionsCard;

	@FindBy(xpath = "//h5[contains(text(), 'Book')]")
	WebElement BookCard;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

		jsHelper = new JavaScriptHelper(driver);
	}

	public void ClickOnElementCard() {
		jsHelper.ScrollIntoViewPage(ElementCard);
		ElementCard.click();
	}

//	public void Forms() {
//	jsHelper.ScrollIntoViewPage(ElementCard);
//		FormsCard.click();
//	}

	@AfterMethod
	public void BackToHomePage() {
		driver.navigate().to("https://demoqa.com/");
	}
}
