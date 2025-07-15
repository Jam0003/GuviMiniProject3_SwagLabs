package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.AddtoCart004;
import Pages03.CartPage005;
import Pages03.LoginPage003;
import Pages03.PlaceOrderPage006;

public class TC004_PlaceOrderFunctionality extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "PlaceOrderFunctionalityData";
		testName = "PlaceOrderFunctionality Test";
		testDescription = "Validate PlaceOrderFunctionality";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void PlaceOrderDDTTest(String Username, String Password, String Type, String Product1, String Price1,
			String ExpectedCount, String ExpectedTotal, String Name, String Country, String City, String Card,
			String Month, String Year, String ExpectedMessage) throws InterruptedException {

		// Step 1: Login
		LoginPage003 login = new LoginPage003(driver);
		login.ClickLoginButton().waitForLoginModalToAppear().LoginUsername(Username).LoginPassword(Password)
				.ClickSubmitButton();

		Thread.sleep(2000);

		// Step 2: Add product to cart (if needed)
		AddtoCart004 addToCart = new AddtoCart004(driver);
		addToCart.addProductsToCart(Product1, null); // Only Product1 for place order

		// Step 3: Go to cart
		CartPage005 cart = addToCart.clickCartButton();

		// Step 4: Click Place Order
		PlaceOrderPage006 orderPage = cart.ClickPlaceOrder();

		// Step 5: Fill details and purchase
		orderPage.enterPurchaseDetails(Name, Country, City, Card, Month, Year).clickPurchaseButton()
				.validatePlaceOrder(Type, ExpectedMessage);
	}
}