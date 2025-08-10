package Pages03;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;

public class LogOutPage006 extends ProjectSpecificationMethods {

	@FindBy(id = "react-burger-menu-btn")
	WebElement OpenMenu;

	@FindBy(id = "logout_sidebar_link")
	WebElement LogOut;

	@FindBy(id = "login-button")
	WebElement loginButton;

	public LogOutPage006(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public LogOutPage006 verifyLogOutVisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Use JavaScript click to avoid element interception

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", OpenMenu);

		Thread.sleep(2000); // Wait for animation
		wait.until(ExpectedConditions.visibilityOf(LogOut));
		Assert.assertTrue(LogOut.isDisplayed(), "Logout button is not displayed!");
		return this;
	}

	// Unified DDT method for logout validation
	public LogOutPage006 validateLogoutFunctionality(String Type) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		if (Type.equals("Logout")) {
			// Click menu button (with fallback to JavaScript click)
			wait.until(ExpectedConditions.elementToBeClickable(OpenMenu));

//				OpenMenu.click();
//				System.out.println("Menu clicked with regular click");

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", OpenMenu);
			System.out.println("Menu clicked with JavaScript click");

			// Wait for menu animation and click logout
			Thread.sleep(3000);
			System.out.println("Menu animation wait completed, looking for logout link");

			wait.until(ExpectedConditions.presenceOfElementLocated(By.id("logout_sidebar_link")));
			System.out.println("Logout element found, clicking with JavaScript");
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", LogOut);

			// Verify logout success
			Thread.sleep(2000);
			System.out.println("Logout click completed, checking for login button");

			wait.until(ExpectedConditions.visibilityOf(loginButton));
			Assert.assertTrue(loginButton.isDisplayed(), "Login button should be visible after logout.");
			System.out.println("User is logged out and Login button is visible.");

		} else {
			throw new RuntimeException("Unknown Type for logout: " + Type);
		}
		return this;
	}
}