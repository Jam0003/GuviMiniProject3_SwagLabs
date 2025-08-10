package Pages03;

import java.time.Duration;
import java.util.List;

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

public class CartPage002 extends ProjectSpecificationMethods {

	
	@FindBy(id ="add-to-cart-sauce-labs-backpack")
	WebElement Product1;

	@FindBy(id ="add-to-cart-sauce-labs-bolt-t-shirt")
	WebElement Product2;

	@FindBy(id ="add-to-cart-sauce-labs-bike-light")
	WebElement Product3;
	
	@FindBy(xpath = " //a[@data-test='shopping-cart-link']")
	WebElement CartButton;

	@FindBy(id = "remove-sauce-labs-bolt-t-shirt")
	WebElement Removebutton;

	@FindBy(id = "checkout")
	WebElement Checkoutbutton;

	public CartPage002(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	// Select product by name (assumes product links are unique)
	public CartPage002 selectProduct() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		// Wait for product link to be clickable
		WebElement product1Link = wait.until(ExpectedConditions.elementToBeClickable(Product1));
		product1Link.click();
		
		// Wait for product link to be clickable
		WebElement product2Link = wait.until(ExpectedConditions.elementToBeClickable(Product2));
		product2Link.click();
		
		// Wait for product link to be clickable
		WebElement product3Link = wait.until(ExpectedConditions.elementToBeClickable(Product3));
		product3Link.click();
		
		// Additional wait to ensure the button is fully loaded
		Thread.sleep(1000);
		
		return this;
	}

	public CartPage002 clickCartButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement cartButton = wait.until(ExpectedConditions.elementToBeClickable(CartButton));
		cartButton.click();
		return this;
	}
	
	public CartPage002 clickremovebutton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement removebutton = wait.until(ExpectedConditions.elementToBeClickable(Removebutton));
		removebutton.click();
		Thread.sleep(5000);
		return this;
	}
	

	
	public PlaceOrderPage003 ClickCheckoutbutton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement checkoutbutton = wait.until(ExpectedConditions.elementToBeClickable(Checkoutbutton));
		checkoutbutton.click();
		 return new PlaceOrderPage003(driver);
		}
}