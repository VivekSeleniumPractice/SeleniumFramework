package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.JavaScriptHelper;

public class ElementsPage {

	WebDriver driver;
	JavaScriptHelper jsHelper;

	@FindBy(xpath = "//span[(text()= 'Text Box')]")
	WebElement textBox;

	@FindBy(xpath = "//input[@id = 'userName']")
	WebElement userName;

	@FindBy(xpath = "//input[@id = 'userEmail']")
	WebElement userEmail;

	@FindBy(xpath = "//input[@id = 'currentAddress']")
	WebElement currentAddress;

	@FindBy(xpath = "//button[@id = 'submit']")
	WebElement submit;

	public ElementsPage(WebDriver driver) throws InterruptedException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		jsHelper = new JavaScriptHelper(driver);
		jsHelper.ZoomOut(50);
		Thread.sleep(15);
	}

	public void TextBox() throws InterruptedException {

		textBox.click();
		Thread.sleep(10);
	}

	public void sendUserName(String name) throws InterruptedException {
		userName.sendKeys(name);
		Thread.sleep(10);
	}

	public void sendEmail(String email) throws InterruptedException {
		userEmail.sendKeys(email);
		Thread.sleep(10);
	}

	public void sendaddress(String address) throws InterruptedException {
		userName.sendKeys(address);
		Thread.sleep(10);
	}

	public void submit() throws InterruptedException {
		jsHelper.ScrollIntoViewPage(submit);
		submit.click();
		Thread.sleep(10);
	}

}
