package Pages03;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;

public class LoginPage003 extends ProjectSpecificationMethods {

	// LoginPage
	@FindBy(id = "login2")
	WebElement LoginButtonid;

	@FindBy(id = "loginusername")
	WebElement enterLoginUsername;

	@FindBy(id = "loginpassword")
	WebElement enterLoginPassword;

	@FindBy(xpath = "//button[text()='Log in']")
	WebElement SubmitLoginButton;

	@FindBy(id = "logout2")
	WebElement LogoutButtonLabel;

	public LoginPage003(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	
	
	// Test if the "Login" button is visible on the homepage.
	public LoginPage003 VisibleLoginButton() {
		Assert.assertTrue(LoginButtonid.isDisplayed(), "Login button should be Displayed");
		System.out.println("'Login' button is displayed");
		return this;
	}

	// Verify that the "Login" button is clickable
	public LoginPage003 EnabledLoginButton() {
		Assert.assertTrue(LoginButtonid.isEnabled(), "Login button should be enabled");
		System.out.println("'Login' button is enabled and clickable.");
		return this;
	}

	// Click on Login button

	public LoginPage003 ClickLoginButton() {
		LoginButtonid.click();
		return this;
	}

	// Wait for login page opens after clicking on login button
	public LoginPage003 waitForLoginModalToAppear() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(enterLoginUsername));
		return this;
	}

	public LoginPage003 LoginUsername(String username) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("loginusername")));
	    driver.findElement(By.id("loginusername")).sendKeys(username);
	    return this;
	}

	public LoginPage003 LoginPassword(String password) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("loginpassword")));
	    driver.findElement(By.id("loginpassword")).sendKeys(password);
	    return this;
	}
	
	// Ensure opening the login window after clicking "Login"
	public HomePage001 ClickSubmitButton() {

		SubmitLoginButton.click();
		return new HomePage001(driver);

	}

	public LoginPage003 validateLoginFunctionality(String Type, String ExpectedMessage) {

		// No alert is required here since it is navigating to the home page
		if (Type.equals("VerifyLoginTestWithValidCredentials")) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement welcomeMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
			String actualText = welcomeMsg.getText();
			Assert.assertEquals(actualText, ExpectedMessage);

		}

		// Ensure WrongPasssword Message alert comes after clicking "Login"
		else if (Type.equals("Verify login with incorrect password")) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());
			Alert simpleAlert = driver.switchTo().alert();

			String alertText = simpleAlert.getText();
			Assert.assertEquals(alertText, ExpectedMessage);
			System.out.println("Alert text is :" + alertText);
			simpleAlert.accept();
		}

		// Ensure "Please fill out Username and Password." Message alert comes after
		// clicking "Login"
		else if (Type.equals("Verify login with empty fields")) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());
			Alert simpleAlert = driver.switchTo().alert();

			String alertText = simpleAlert.getText();
			Assert.assertEquals(alertText, ExpectedMessage);
			System.out.println("Alert text is :" + alertText);
			simpleAlert.accept();
		}

		// unable to verify the invalid email format since the email functionality is
		// not available in the application

		return this;
	}

	public LoginPage003 verifyPasswordIsMasked() {
		String typeAttribute = enterLoginPassword.getAttribute("type");
		System.out.println("Type attribute value is: " + typeAttribute);
		Assert.assertEquals(typeAttribute, "password", "Password field should mask input");

		return this;

	}

}
