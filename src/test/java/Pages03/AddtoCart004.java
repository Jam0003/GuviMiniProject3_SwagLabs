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

public class AddtoCart004 extends ProjectSpecificationMethods {

	@FindBy(className = "price-container")
	WebElement Price;

	@FindBy(id = "more-information")
	WebElement Description;

	@FindBy(xpath = "//a[contains(text(),'Add to cart')]")
	WebElement AddtoCartButton;

	@FindBy(xpath = "//a[@class='nav-link']")
	WebElement HomeLogo;

	@FindBy(xpath = "//a[text()='Cart']")
	WebElement CartButton;

	public AddtoCart004(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public AddtoCart004 validatePrice() {
		Assert.assertTrue(Price.isDisplayed());
		System.out.println("Price: " + Price.getText().trim());
		return this;
	}

	public AddtoCart004 validateDescription() {
		Assert.assertTrue(Description.isDisplayed());
		System.out.println("Description: " + Description.getText().trim());
		return this;
	}

	// Select product by name (assumes product links are unique)
	public AddtoCart004 selectProduct(String productName) throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		// Wait for product link to be clickable
		WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(productName)));
		productLink.click();
		
		// Wait for page to load and Add to cart button to be visible
		wait.until(ExpectedConditions.visibilityOf(AddtoCartButton));
		
		// Additional wait to ensure the button is fully loaded
		Thread.sleep(1000);
		
		return this;
	}

	// Add currently selected product to cart and handle alert
	public AddtoCart004 addCurrentProductToCart() {
		AddtoCartButton.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert simpleAlert = driver.switchTo().alert();
		String alertText = simpleAlert.getText();
		System.out.println("Alert text is: " + alertText);
		Assert.assertEquals(alertText, "Product added.", "Alert text does not match expected value.");
		simpleAlert.accept();
		return this;
	}

	// Add products to cart based on DDT data
	public AddtoCart004 addProductsToCart(String Product1, String Product2) throws InterruptedException {
		if (Product1 != null && !Product1.isEmpty()) {
			selectProduct(Product1);
			addCurrentProductToCart();
			driver.navigate().to("https://www.demoblaze.com/index.html");
			Thread.sleep(2000);
		}
		if (Product2 != null && !Product2.isEmpty()) {
			selectProduct(Product2);
			addCurrentProductToCart();
			driver.navigate().to("https://www.demoblaze.com/index.html");
			Thread.sleep(2000);
		}
		return this;
	}

	public CartPage005 clickCartButton() {
		CartButton.click();
		return new CartPage005(driver);
	}

	// --- NEW UI/UX METHODS BELOW ---

	// Check if the "Add to cart" button is visible on the product detail page
	public AddtoCart004 isAddToCartButtonVisible(String productName) throws InterruptedException {
		selectProduct(productName); // Navigate to product detail page
		Assert.assertTrue(AddtoCartButton.isDisplayed(), "\"Add to cart\" button is not visible!");
		System.out.println("\"Add to cart\" button is visible for product: " + productName);
		return this;
	}

	// Check if the "Add to cart" button is clickable on the product detail page
	public AddtoCart004 isAddToCartButtonClickable(String productName) throws InterruptedException {
		selectProduct(productName); // Navigate to product detail page
		Assert.assertTrue(AddtoCartButton.isEnabled(), "\"Add to cart\" button is not clickable!");
		System.out.println("\"Add to cart\" button is clickable for product: " + productName);
		return this;
	}

	// Unified DDT method for Add to Cart UI/UX checks
	public AddtoCart004 validateAddToCartButtonFunctionality(String Type, String productName) throws InterruptedException {
		if (Type.equals("AddToCartButtonVisible")) {
			isAddToCartButtonVisible(productName);
		} else if (Type.equals("AddToCartButtonClickable")) {
			isAddToCartButtonClickable(productName);
		} else {
			throw new RuntimeException("Unknown Type for Add to Cart UI/UX: " + Type);
		}
		return this;
	}
}