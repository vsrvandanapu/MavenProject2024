package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	// WebElements - Locators
		@FindBy(id = "username") WebElement txtboxUsername;

		@FindBy(name = "pw") WebElement txtboxPassword;

		@FindBy(xpath = "//input[@value='Log In']") WebElement btnLogin;

		// Methods to interact with the webelements
		public void typeUserName() {
			txtboxUsername.sendKeys("srinivas@cisolutions.com");
		}

		public void typePassword() {
			txtboxPassword.sendKeys("Selenium@1");
		}

		public void clickOnLoginButton() {
			btnLogin.click();
		}

		public void loginToApplication() {

			txtboxUsername.sendKeys("srinivas@cisolutions.com");
			txtboxPassword.sendKeys("Selenium@1");
			btnLogin.click();
		}

		public void loginToApplication(String uName, String pwd) {

			txtboxUsername.sendKeys(uName);
			txtboxPassword.sendKeys(pwd);
			btnLogin.click();
		}
}
