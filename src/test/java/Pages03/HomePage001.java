package Pages03;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;
import Pages03.SignupPage002;

public class HomePage001 extends ProjectSpecificationMethods {

	@FindBy(id = "signin2")
	WebElement Displaysignup;

	@FindBy(id = "signInModalLabel")
	WebElement signuplabel;

	public HomePage001(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Test if the "Sign up" button is visible on the homepage.
	public HomePage001 VisibleSignupButton() {
		Assert.assertTrue(Displaysignup.isDisplayed());

		return this;

	}

	// Verify that the "SignUp" button is clickable
	public HomePage001 EnabledSignupButton() {
		Assert.assertTrue(Displaysignup.isEnabled());

		return this;
	}

	// DDT method for home page UI/UX checks
	public HomePage001 validateHomePageSignupFunctionality(String Type) {
		if (Type.equals("SignupButtonVisible")) {
			Assert.assertTrue(Displaysignup.isDisplayed(), "\"Sign up\" button is not visible!");
		} else if (Type.equals("SignupButtonClickable")) {
			Assert.assertTrue(Displaysignup.isEnabled(), "\"Sign up\" button is not clickable!");
		}

		return this;
	}

	// Ensure opening the sign up window after clicking "Sign up"
	public SignupPage002 clicksignup() {
		Displaysignup.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(signuplabel));

		Assert.assertTrue(signuplabel.isDisplayed());

		return new SignupPage002(driver);
	}

}
