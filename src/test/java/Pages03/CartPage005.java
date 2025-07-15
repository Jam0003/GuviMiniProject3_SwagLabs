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

public class CartPage005 extends ProjectSpecificationMethods {
	@FindBy(xpath = "//tr[contains(@class, 'success')]")
	List<WebElement> CartItems;

	@FindBy(xpath = "//a[text()='Nokia lumia 1520']")
	WebElement AddedNokiaProduct;

	@FindBy(xpath = "(//a[text()='Delete'])[1]")
	WebElement deletebutton;

	@FindBy(xpath = "(//a[text()='Delete'])[1]")
	List<WebElement> DeleteButton;

	@FindBy(id = "totalp")
	WebElement TotalPrice;

	@FindBy(xpath = "//button[text()='Place Order']")
	WebElement PlaceOrderButton;

	@FindBy(id = "orderModalLabel")
	WebElement PlaceOrderLabel;

	public CartPage005(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public CartPage005 verifyMultipleProductsInCart(String type, int expectedCount, String title1, String price1,
			String title2, String price2) {
		if (type.equals("VerifyMultipleProducts")) {
			int actualCount = CartItems.size();
			Assert.assertEquals(actualCount, expectedCount, "Cart item count mismatch");
			Assert.assertTrue(driver.getPageSource().contains(title1), "Missing title: " + title1);
			Assert.assertTrue(driver.getPageSource().contains(price1), "Missing price: " + price1);
			Assert.assertTrue(driver.getPageSource().contains(title2), "Missing title: " + title2);
			Assert.assertTrue(driver.getPageSource().contains(price2), "Missing price: " + price2);
			System.out.println("All products and prices found in cart");
		}
		return this;
	}

	public CartPage005 DisplayDeleteOption() {
		Assert.assertTrue(deletebutton.isDisplayed());
		return this;
	}

	public CartPage005 VerfiyEnableDeleteOption() {
		Assert.assertTrue(deletebutton.isEnabled());
		return this;
	}

	public CartPage005 checkCartItemCount(int expected) {
		Assert.assertEquals(CartItems.size(), expected);
		return this;
	}

	public CartPage005 deleteFirstItem() throws InterruptedException {
		if (!DeleteButton.isEmpty()) {
			DeleteButton.get(0).click();
			Thread.sleep(2000);
		}
		return this;
	}

	public CartPage005 checkTotalPrice(int expectedPrice) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.presenceOfElementLocated(By.id("totalp")));
			String priceText = TotalPrice.getText().trim();
			if (expectedPrice == 0) {
				if (priceText.isEmpty() || priceText.equals("0")) {
					System.out.println("Cart is empty, total price is zero as expected.");
					return this;
				} else {
					int actualPrice = Integer.parseInt(priceText);
					Assert.assertEquals(actualPrice, 0, "Cart should be empty, but total price is not zero!");
					return this;
				}
			}
			if (priceText.isEmpty()) {
				throw new RuntimeException("Total price text is empty, but expected: " + expectedPrice);
			}
			int actualPrice = Integer.parseInt(priceText);
			System.out.println("Total price shown: " + actualPrice);
			Assert.assertEquals(actualPrice, expectedPrice, "Cart total price mismatch");
		} catch (Exception e) {
			System.out.println("Failed to check total price: " + e.getMessage());
			throw new RuntimeException("Total price check failed", e);
		}
		return this;
	}

	public CartPage005 clearCart() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		while (!DeleteButton.isEmpty()) {
			DeleteButton.get(0).click();
			Thread.sleep(1000);
			driver.navigate().to("https://www.demoblaze.com/cart.html");
			wait.until(ExpectedConditions.presenceOfElementLocated(By.id("totalp")));
		}
		return this;
	}

	public CartPage005 CheckDeletedNokiaProdcutIsAvailableinUI() {
		List<WebElement> deletedProduct = driver.findElements(By.xpath("//a[text()='Nokia lumia 1520']"));
		Assert.assertTrue(deletedProduct.isEmpty(), "Deleted product is still visible in the cart!");
		return this;
	}

	public CartPage005 VerifyPlaceOrderButton() {
		Assert.assertTrue(PlaceOrderButton.isDisplayed(), "Place Order button not visible");
		return this;
	}

	public PlaceOrderPage006 ClickPlaceOrder() {
		PlaceOrderButton.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(PlaceOrderLabel));
		Assert.assertTrue(PlaceOrderLabel.isDisplayed(), "Place Order modal title not visible");
		return new PlaceOrderPage006(driver);
	}

	// Unified validation method for DDT-driven cart scenarios
	public CartPage005 validateCartFunctionality(String Type, String ExpectedMessage, int expectedCount,
			int expectedTotal, String Product1, String Price1, String Product2, String Price2)
			throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		if (Type.equals("AddSingleProduct") || Type.equals("AddMultipleProducts")) {
			this.checkCartItemCount(expectedCount).checkTotalPrice(expectedTotal);
		} else if (Type.equals("AddAndRemoveProduct")) {
			this.deleteFirstItem().checkCartItemCount(expectedCount).checkTotalPrice(expectedTotal)
					.CheckDeletedNokiaProdcutIsAvailableinUI();
		} else {
			System.out.println("Unsupported test Type in Excel: " + Type);
		}
		return this;
	}
}