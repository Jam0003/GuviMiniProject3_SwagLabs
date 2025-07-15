package Pages03;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base02.ProjectSpecificationMethods;

public class UiUxPage009 extends ProjectSpecificationMethods {

	@FindBy(xpath = "//div[@id='tbodyid']/div")
	List<WebElement> ProductCards;

	public UiUxPage009(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public UiUxPage009 validateUiUxFunctionality(String Type) throws InterruptedException {

		if (Type.equals("ProductTileAlignment")) {
			Assert.assertTrue(ProductCards.size() > 1, "Not enough product cards to check alignment.");
			int width = ProductCards.get(0).getSize().getWidth();
			for (WebElement card : ProductCards) {
				Assert.assertEquals(card.getSize().getWidth(), width, "Product card widths are not consistent!");
			}
			System.out.println("Product tiles are consistently aligned.");
		}

		else if (Type.equals("FontConsistency")) {
			String bodyFont = driver.findElement(By.tagName("body")).getCssValue("font-family");
			String cardFont = ProductCards.get(0).getCssValue("font-family");
			Assert.assertEquals(cardFont, bodyFont, "Font family is not consistent!");
			System.out.println("Font style is consistent.");
		}

		else {
			throw new RuntimeException("Unknown Type for UI/UX: " + Type);
		}
		return this;
	}

	// Select product by name (like AddtoCart004)
	public UiUxPage009 selectProduct(String productName) {
		WebElement productLink = driver.findElement(By.linkText(productName));
		productLink.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Add to cart']")));
		return this;
	}
}