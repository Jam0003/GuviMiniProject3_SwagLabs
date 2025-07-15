package Pages03;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;

public class LogOutPage008 extends ProjectSpecificationMethods {

	@FindBy(id = "logout2")
	WebElement LogOut;

	@FindBy(id = "login2")
	WebElement loginButton;

	public LogOutPage008(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public LogOutPage008 verifyLogOutVisible() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(LogOut));
		Assert.assertTrue(LogOut.isDisplayed(), "Logout button is not displayed!");
		return this;
	}

	// Unified DDT method for logout validation
	public LogOutPage008 validateLogoutFunctionality(String Type, String ExpectedMessage) {
		if (Type.equals("Logout")) {
			LogOut.click();
			Assert.assertTrue(loginButton.isDisplayed(), "Login button should be visible after logout.");
			System.out.println("User is logged out and Login button is visible.");
		} else {
			throw new RuntimeException("Unknown Type for logout: " + Type);
		}
		return this;
	}
}