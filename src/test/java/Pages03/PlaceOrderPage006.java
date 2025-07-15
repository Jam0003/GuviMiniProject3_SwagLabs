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

public class PlaceOrderPage006 extends ProjectSpecificationMethods {

	@FindBy(id = "name")
	WebElement Name;
	@FindBy(id = "country")
	WebElement Country;
	@FindBy(id = "city")
	WebElement City;
	@FindBy(id = "card")
	WebElement Card;
	@FindBy(id = "month")
	WebElement Month;
	@FindBy(id = "year")
	WebElement Year;
	@FindBy(xpath = "//button[text()='Purchase']")
	WebElement PurchaseButton;

	public PlaceOrderPage006(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Fill purchase details (can be blank for empty form)
	public PlaceOrderPage006 enterPurchaseDetails(String name, String country, String city, String card, String month,
			String year) {
		if (name != null && !name.isEmpty())
			Name.sendKeys(name);
		if (country != null && !country.isEmpty())
			Country.sendKeys(country);
		if (city != null && !city.isEmpty())
			City.sendKeys(city);
		if (card != null && !card.isEmpty())
			Card.sendKeys(card);
		if (month != null && !month.isEmpty())
			Month.sendKeys(month);
		if (year != null && !year.isEmpty())
			Year.sendKeys(year);
		return this;
	}

	// Click Purchase button
	public PlaceOrderPage006 clickPurchaseButton() {
		PurchaseButton.click();
		return this;
	}

	// Unified validation method
	public PlaceOrderPage006 validatePlaceOrder(String Type, String ExpectedMessage) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (Type.equals("PlaceOrderValid")) {
			// Wait for confirmation dialog
			WebElement confirmation = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.className("sweet-alert")));
			String confirmationText = confirmation.getText();
			System.out.println("Confirmation dialog text: " + confirmationText);

			// Assert confirmation contains expected message
			Assert.assertTrue(confirmationText.contains(ExpectedMessage),
					"Confirmation dialog does not contain expected message!");

			// Use contains for ID and Amount (case-insensitive)
			Assert.assertTrue(confirmationText.toLowerCase().contains("id:"), "No order ID!");
			Assert.assertTrue(confirmationText.toLowerCase().contains("amount:"), "Amount not shown!");
		} else if (Type.equals("PlaceOrderEmpty")) {
			// Wait for alert or modal to remain open
			try {
				wait.until(ExpectedConditions.alertIsPresent());
				Alert alert = driver.switchTo().alert();
				String alertText = alert.getText();
				Assert.assertEquals(alertText, ExpectedMessage, "Alert text does not match expected!");
				System.out.println("Alert text is: " + alertText);
				alert.accept();
			} catch (Exception e) {
				// If no alert, check if modal is still open (order not placed)
				boolean isModalOpen = driver.findElement(By.id("orderModal")).isDisplayed();
				Assert.assertTrue(isModalOpen, "Order modal should remain open when fields are empty!");
			}
		}
		return this;
	}
}