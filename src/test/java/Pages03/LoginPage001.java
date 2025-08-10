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

public class LoginPage001 extends ProjectSpecificationMethods {

	// LoginPage
	@FindBy(id = "user-name")
	WebElement enterLoginUsername;

	@FindBy(id = "password")
	WebElement enterLoginPassword;

	@FindBy(id = "login-button")
	WebElement SubmitLoginButton;

	@FindBy(xpath = "//span[text()='Products']")
	WebElement ProductLabel;

	@FindBy(xpath = "//h3[@data-test='error']")
	WebElement WrongPasswordErrorMessage;

	@FindBy(xpath = "//h3[@data-test='error']")
	WebElement SubmitWithBlankfields;
	
	public LoginPage001(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	
	
	// Test if the "Login" button is visible on the homepage.
	public LoginPage001 VisibleLoginButton() {
		Assert.assertTrue(SubmitLoginButton.isDisplayed(), "Login button should be Displayed");
		System.out.println("'Login' button is displayed");
		return this;
	}

	// Verify that the "Login" button is clickable
	public LoginPage001 EnabledLoginButton() {
		Assert.assertTrue(SubmitLoginButton.isEnabled(), "Login button should be enabled");
		System.out.println("'Login' button is enabled and clickable.");
		return this;
	}


	public LoginPage001 LoginUsername(String username) {
	    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	  //  wait.until(ExpectedConditions.elementToBeClickable(By.id("loginusername")));
		enterLoginUsername.sendKeys(username);
	    return this;
	}

	public LoginPage001 LoginPassword(String password) {
	   // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	   // wait.until(ExpectedConditions.elementToBeClickable(By.id("loginpassword")));
		enterLoginPassword.sendKeys(password);
	    return this;
	}
	
	// Click on Login button

	public LoginPage001 ClickLoginButton() {
		SubmitLoginButton.click();
		return this;
	}


	public LoginPage001 validateLoginFunctionality(String Type, String ExpectedMessage) {

		// No alert is required here since it is navigating to the home page
		if (Type.equals("VerifyLoginTestWithValidCredentials")) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement ProductTextLabel = wait.until(ExpectedConditions.visibilityOf(ProductLabel));
			String actualText = ProductTextLabel.getText();
			Assert.assertEquals(actualText, ExpectedMessage);

		}

		// Ensure WrongPasssword Message alert comes after clicking "Login"
		else if (Type.equals("Verify login with incorrect password")) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			String errorText = WrongPasswordErrorMessage.getText();
			Assert.assertEquals(errorText, ExpectedMessage);
			System.out.println("Email error message is: " + errorText);
		}

		// Ensure "Please fill out Username and Password." Message alert comes after
		// clicking "Login"
		else if (Type.equals("Verify login with empty fields")) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			String errorText = SubmitWithBlankfields.getText();
			Assert.assertEquals(errorText, ExpectedMessage);
			System.out.println("Email error message is: " + errorText);
		}


		return this;
	}

	public LoginPage001 verifyPasswordIsMasked() {
		String typeAttribute = enterLoginPassword.getAttribute("type");
		System.out.println("Type attribute value is: " + typeAttribute);
		Assert.assertEquals(typeAttribute, "password", "Password field should mask input");

		return this;

	}

}
