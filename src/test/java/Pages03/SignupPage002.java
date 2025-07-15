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

public class SignupPage002 extends ProjectSpecificationMethods {

	// SignupPage
	@FindBy(id = "sign-username")
	WebElement SignUpUsername;

	@FindBy(id = "sign-password")
	WebElement SignUppassword;

	@FindBy(xpath = "//button [text() ='Sign up']")
	WebElement SubmitSignupButton;

	public SignupPage002(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Wait for login page opens after clicking on login button
	public SignupPage002 waitForSignupModalToAppear() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(SignUpUsername));
		return this;
	}

	// Enter all the fields to create a user in the signup page

	public SignupPage002 enterSignUpUsername(String username) {

		sendKeysMethod(SignUpUsername, username);
		return this;
	}

	public SignupPage002 enterSignUppassword(String password) {

		sendKeysMethod(SignUppassword, password);
		return this;
	}

	public HomePage001 ClickSignupButton() {

		SubmitSignupButton.click();
		return new HomePage001(driver);

	}

	public SignupPage002 validateSignupFunctionality(String Type, String ExpectedMessage) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.alertIsPresent());
		Alert simpleAlert = driver.switchTo().alert();

		// Verify user sign-up with unique credentials
		if (Type.equals("VerifyUserSignupWithUniqueCredentials")) {

			String alertText = simpleAlert.getText();
			Assert.assertEquals(alertText, ExpectedMessage);
			System.out.println("Alert text is :" + alertText);
			simpleAlert.accept();

		}

		// Verify sign-up with existing username
		else if (Type.equals("VerifySignupWithExistingUsername")) {

			String alertText = simpleAlert.getText();
			Assert.assertEquals(alertText, ExpectedMessage);
			System.out.println("Alert text is :" + alertText);
			simpleAlert.accept();

		}

		// Verify sign-up with empty fields
		else if (Type.equals("VerifySignupWithEmptyFields")) {

			String alertText = simpleAlert.getText();
			Assert.assertEquals(alertText, ExpectedMessage);
			System.out.println("Alert text is :" + alertText);
			simpleAlert.accept();
		}
		return this;

	}

}
