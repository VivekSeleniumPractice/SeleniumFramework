package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ElementsPage;
import pages.HomePage;

public class ElementPageTest extends BaseTest {

	@Test
	public void elementsTest() throws InterruptedException {

		HomePage home = new HomePage(driver);
		home.ClickOnElementCard();

		ElementsPage Elements = new ElementsPage(driver);
		Elements.TextBox();
		Elements.sendUserName("Vivek Kumar");
		Elements.sendEmail("viveksharma11152@gmail.com");
		Elements.sendaddress("New Colony Om Niwas Gannipur");
		Elements.submit();

		home.BackToHomePage();

//		home.Forms();
	}
}
