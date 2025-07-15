package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.AddtoCart004;
import Pages03.CartPage005;
import Pages03.LoginPage003;

public class TC003_CartFunctionalityTests extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "CartFunctionalityData";
		testName = "CartFunctionality Test";
		testDescription = "Validate CartFunctionality";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void CartFunctionalityTest(String Username, String Password, String Type, String Product1, String Price1,
			String Product2, String Price2, String ExpectedCountStr, String ExpectedTotalStr, String ExpectedMessage)
			throws InterruptedException {

		// UI/UX checks for Add to Cart button
		if (Type.equals("AddToCartButtonVisible") || Type.equals("AddToCartButtonClickable")) {
			new AddtoCart004(driver).validateAddToCartButtonFunctionality(Type, Product1);
			return; // Skip the rest for UI/UX checks
		}

		int expectedCount = Integer.parseInt(ExpectedCountStr);
		int expectedTotal = Integer.parseInt(ExpectedTotalStr);

		// Step 1: Login
		LoginPage003 login = new LoginPage003(driver);
		login.ClickLoginButton().waitForLoginModalToAppear().LoginUsername(Username).LoginPassword(Password)
				.ClickSubmitButton();

		Thread.sleep(3000); // Let page load

		// Step 2: Add products to cart using page method
		AddtoCart004 addToCart = new AddtoCart004(driver);
		addToCart.addProductsToCart(Product1, Product2);

		// Step 3: Go to cart and validate
		CartPage005 cart = addToCart.clickCartButton();
		cart.validateCartFunctionality(Type, ExpectedMessage, expectedCount, expectedTotal, Product1, Price1, Product2,
				Price2);
	}
}