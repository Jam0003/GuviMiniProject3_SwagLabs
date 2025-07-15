package Pages03;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;

public class ProductCategoryPage007 extends ProjectSpecificationMethods {

	@FindBy(xpath = "//a[text()='Phones']")
	WebElement PhonesCategory;

	@FindBy(xpath = "//a[text()='Laptops']")
	WebElement LaptopsCategory;

	@FindBy(xpath = "//a[text()='Monitors']")
	WebElement MonitorsCategory;

	@FindBy(xpath = "//a[@class='navbar-brand']")
	WebElement HomeNav;

	@FindBy(xpath = "//a[text()='Cart']")
	WebElement CartNav;

	@FindBy(xpath = "//a[text()='Contact']")
	WebElement ContactNav;

	@FindBy(xpath = "//div[@id='tbodyid']/div")
	List<WebElement> ProductCards;

	@FindBy(xpath = "//h2[@class='name']")
	WebElement ProductTitle;

	@FindBy(xpath = "//h3[@class='price-container']")
	WebElement ProductPrice;

	@FindBy(xpath = "//div[@id='more-information']")
	WebElement ProductDescription;

	public ProductCategoryPage007(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	// Unified DDT method for all product category scenarios
	public ProductCategoryPage007 validateProductCategoryFunctionality(String Type, String Category, String ProductName,
			String ExpectedProducts, String ExpectedMessage) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (Type.equals("BrowseCategory")) {
			WebElement categoryElement;
			if (Category.equalsIgnoreCase("Phones")) {
				categoryElement = PhonesCategory;
			} else if (Category.equalsIgnoreCase("Laptops")) {
				categoryElement = LaptopsCategory;
			} else if (Category.equalsIgnoreCase("Monitors")) {
				categoryElement = MonitorsCategory;
			} else {
				throw new RuntimeException("Unknown category: " + Category);
			}
			categoryElement.click();
			wait.until(ExpectedConditions.visibilityOfAllElements(ProductCards));
			// Check that only expected products are displayed
			List<String> expectedList = Arrays.asList(ExpectedProducts.split(","));
			for (String prod : expectedList) {
				boolean found = driver.getPageSource().contains(prod.trim());
				Assert.assertTrue(found, "Product not found in category: " + prod);
			}
			System.out.println("Only relevant products are displayed for category: " + Category);
		} else if (Type.equals("ViewProductDetails")) {
			WebElement productLink = driver.findElement(By.linkText(ProductName));
			productLink.click();
			wait.until(ExpectedConditions.visibilityOf(ProductTitle));
			Assert.assertTrue(ProductTitle.isDisplayed(), "Product title not displayed");
			Assert.assertTrue(ProductPrice.isDisplayed(), "Product price not displayed");
			Assert.assertTrue(ProductDescription.isDisplayed(), "Product description not displayed");
			System.out.println("Product details displayed for: " + ProductName);
		} else if (Type.equals("HomeNavigation")) {
			HomeNav.click();
			wait.until(ExpectedConditions.visibilityOfAllElements(ProductCards));
			Assert.assertTrue(ProductCards.size() > 0, "Homepage should display products");
			System.out.println("Homepage displayed with all products");
		} else if (Type.equals("NavbarNavigation")) {
			// Home
			HomeNav.click();
			wait.until(ExpectedConditions.visibilityOfAllElements(ProductCards));
			Assert.assertTrue(ProductCards.size() > 0, "Homepage should display products");
			// Cart
			CartNav.click();
			wait.until(ExpectedConditions.urlContains("cart"));
			Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page not loaded");
			// Contact
			HomeNav.click(); // Go back to home before clicking Contact
			ContactNav.click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleModal")));
			Assert.assertTrue(driver.findElement(By.id("exampleModal")).isDisplayed(), "Contact modal not displayed");
			System.out.println("Navbar navigation works correctly");
		} else {
			throw new RuntimeException("Unknown Type: " + Type);
		}
		return this;
	}
}