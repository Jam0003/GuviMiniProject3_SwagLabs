package Pages03;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;

public class UiUxPage005 extends ProjectSpecificationMethods {

	// Product inventory elements
	@FindBy(xpath = "//div[@class='inventory_item']")
	List<WebElement> ProductCards;

	@FindBy(xpath = "//div[@class='inventory_item_name']")
	List<WebElement> ProductNames;

	@FindBy(xpath = "//div[@class='inventory_item_price']")
	List<WebElement> ProductPrices;

	@FindBy(xpath = "//button[contains(@class,'btn_inventory')]")
	List<WebElement> AddToCartButtons;

	// Header elements
	@FindBy(className = "app_logo")
	WebElement AppLogo;

	@FindBy(className = "shopping_cart_link")
	WebElement ShoppingCartIcon;

	@FindBy(id = "react-burger-menu-btn")
	WebElement HamburgerMenu;

	// Footer elements
	@FindBy(xpath = "//div[@class='footer']")
	WebElement Footer;

	@FindBy(xpath = "//div[@class='footer_copy']")
	WebElement FooterText;

	public UiUxPage005(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public UiUxPage005 validateUiUxFunctionality(String Type) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		System.out.println("Starting UI/UX validation for Type = '" + Type + "'");

		if (Type.equals("ProductTileAlignment")) {
			System.out.println("Checking product tile alignment");

			// Ensure we have product cards to test
			Assert.assertTrue(ProductCards.size() > 1, "Not enough product cards to check alignment.");

			// Check width consistency
			int expectedWidth = ProductCards.get(0).getSize().getWidth();
			for (int i = 0; i < ProductCards.size(); i++) {
				WebElement card = ProductCards.get(i);
				int actualWidth = card.getSize().getWidth();
				Assert.assertEquals(actualWidth, expectedWidth, "Product card " + (i + 1) + " width (" + actualWidth
						+ ") doesn't match expected (" + expectedWidth + ")");
			}

			// Check height consistency
			int expectedHeight = ProductCards.get(0).getSize().getHeight();
			for (int i = 0; i < ProductCards.size(); i++) {
				WebElement card = ProductCards.get(i);
				int actualHeight = card.getSize().getHeight();
				Assert.assertEquals(actualHeight, expectedHeight, "Product card " + (i + 1) + " height (" + actualHeight
						+ ") doesn't match expected (" + expectedHeight + ")");
			}

			System.out.println("SUCCESS: All " + ProductCards.size() + " product tiles are consistently aligned.");
		}

		else if (Type.equals("FontConsistency")) {
			System.out.println("Checking font consistency across elements");

			// Get base font from body
			String bodyFont = driver.findElement(By.tagName("body")).getCssValue("font-family");
			System.out.println("Body font family: " + bodyFont);

			// Check product name fonts
			for (int i = 0; i < Math.min(3, ProductNames.size()); i++) {
				String productFont = ProductNames.get(i).getCssValue("font-family");
				Assert.assertTrue(
						productFont.contains("Arial") || productFont.contains("Helvetica")
								|| productFont.contains("sans-serif"),
						"Product name font is not consistent with design standards");
			}

			// Check logo font
			String logoFont = AppLogo.getCssValue("font-family");
			Assert.assertNotNull(logoFont, "Logo font family should be defined");

			System.out.println("SUCCESS: Font consistency validated across elements.");
		}

		else if (Type.equals("AddToCartButtonsUsability")) {
			System.out.println("Checking button usability");

			// Check Add to Cart button properties
			for (WebElement button : AddToCartButtons) {
				if (button.isDisplayed()) {
					// Check button size (should be large enough for easy clicking)
					Dimension buttonSize = button.getSize();
					Assert.assertTrue(buttonSize.getWidth() >= 100, "Button width should be at least 100px");
					Assert.assertTrue(buttonSize.getHeight() >= 30, "Button height should be at least 30px");

					// Check button text
					String buttonText = button.getText();
					Assert.assertFalse(buttonText.isEmpty(), "Button should have descriptive text");

					// Check if button is clickable
					Assert.assertTrue(button.isEnabled(), "Button should be enabled and clickable");

					break; // Test only the first visible button
				}
			}

			System.out.println("SUCCESS: Button usability validated.");
		}

		else {
			System.out.println("ERROR: Unknown Type for UI/UX validation: " + Type);
			throw new RuntimeException("Unknown Type for UI/UX: " + Type);
		}

		System.out.println("UI/UX validation completed for Type = '" + Type + "'");
		return this;
	}

}