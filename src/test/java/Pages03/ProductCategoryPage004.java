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

public class ProductCategoryPage004 extends ProjectSpecificationMethods {

	@FindBy(id = "back-to-products")
	WebElement BacktoProductsButton;

	@FindBy(xpath = "//a[@data-test='shopping-cart-link']")
	WebElement CartButton;

	@FindBy(xpath = "//span[text()='Your Cart']")
	WebElement YourCartLabel;

	@FindBy(xpath = "//span[text()='Products']")
	WebElement ProductsLabel;

	@FindBy(xpath = "//div[text()='Sauce Labs Backpack']")
	WebElement ProductTitle;

	@FindBy(xpath = "//div[@data-test=\"inventory-item-price\"]")
	WebElement ProductPrice;

	@FindBy(xpath = "//div[@data-test=\"inventory-item-desc\"]")
	WebElement ProductDescription;

	public ProductCategoryPage004(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public ProductCategoryPage004 validateProductCategoryFunctionality(String Type, String ProductName) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (Type.equals("ViewProductDetails")) {
			ProductTitle.click();
			wait.until(ExpectedConditions.visibilityOf(ProductTitle));
			Assert.assertTrue(ProductTitle.isDisplayed(), "Product title not displayed");
			Assert.assertTrue(ProductPrice.isDisplayed(), "Product price not displayed");
			Assert.assertTrue(ProductDescription.isDisplayed(), "Product description not displayed");
			System.out.println("Product details displayed for: " + ProductName);
		} else if (Type.equals("HomeNavigation")) {
			ProductTitle.click();
			wait.until(ExpectedConditions.visibilityOf(BacktoProductsButton));
			BacktoProductsButton.click();
			wait.until(ExpectedConditions.urlContains("inventory"));
			Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Hompage page not loaded");
			System.out.println("Homepage displayed with all products");
		} else if (Type.equals("CartNavigation")) {
			wait.until(ExpectedConditions.visibilityOf(CartButton));
			CartButton.click();
			wait.until(ExpectedConditions.urlContains("cart"));
			Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page not loaded");
			System.out.println("Cartpage displayed");
		} else {
			throw new RuntimeException("Unknown Type: " + Type);
		}
		return this;
	}
}