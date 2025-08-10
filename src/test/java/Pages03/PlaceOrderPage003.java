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

public class PlaceOrderPage003 extends ProjectSpecificationMethods {

	@FindBy(id = "first-name")
	WebElement firstname;

	@FindBy(id = "last-name")
	WebElement lastname;

	@FindBy(id = "postal-code")
	WebElement postalcode;

	@FindBy(id = "continue")
	WebElement continueButton;

	@FindBy(id = "finish")
	WebElement finishButton;

	@FindBy(xpath = "//h2[text()='Thank you for your order!']")
	WebElement ThankyouConfirmation;

	@FindBy(xpath = "//h3[@data-test='error']")
	WebElement PlaceOrderWithEmptyFields;

	public PlaceOrderPage003(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Fill purchase details (can be blank for empty form)
	public PlaceOrderPage003 enterPurchaseDetails(String Firstname, String Lastname, String Postalcode)
			throws InterruptedException {
		if (Firstname != null && !Firstname.isEmpty())
			firstname.sendKeys(Firstname);
		Thread.sleep(500);
		if (Lastname != null && !Lastname.isEmpty())
			lastname.sendKeys(Lastname);
		Thread.sleep(500);
		if (Postalcode != null && !Postalcode.isEmpty())
			postalcode.sendKeys(Postalcode);
		Thread.sleep(500);
		return this;
	}

	// Click Purchase button
	public PlaceOrderPage003 continueButton() throws InterruptedException {
		continueButton.click();
		 Thread.sleep(500);
		return this;
	}

	// Unified validation method
	public PlaceOrderPage003 validatePlaceOrder(String Type, String ExpectedMessage) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (Type.equals("PlaceOrderValid")) {

			wait.until(ExpectedConditions.elementToBeClickable(finishButton));
			finishButton.click();
			Thread.sleep(2000);
			
			// Wait for confirmation dialog
			WebElement confirmation = wait.until(ExpectedConditions.visibilityOf(ThankyouConfirmation));
			String confirmationText = confirmation.getText();
			System.out.println("Order completion message: " + confirmationText);

			// Assert confirmation contains expected message
			Assert.assertTrue(confirmationText.contains(ExpectedMessage),
					"Confirmation message does not contain expected text!");

		} else if (Type.equals("PlaceOrderEmpty")) {
			// Wait for alert or modal to remain open
			WebElement Errortext = wait.until(ExpectedConditions.visibilityOf(PlaceOrderWithEmptyFields));
			String errorTextValue = Errortext.getText();
			Assert.assertEquals(errorTextValue, ExpectedMessage, "Alert text does not match expected!");
			System.out.println("Alert text is: " + errorTextValue);
		}

		 else {
				System.out.println("DEBUG: No matching condition found for Type = '" + Type + "'");
				System.out.println("DEBUG: Available conditions are 'PlaceOrderValid' and 'PlaceOrderEmpty'");
			}
		return this;
	}

}