package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;

import Pages03.CartPage002;
import Pages03.LoginPage001;
import Pages03.PlaceOrderPage003;

public class TC003_PlaceOrderFunctionality extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "PlaceOrderFunctionalityData";
		testName = "PlaceOrderFunctionality Test";
		testDescription = "Validate PlaceOrderFunctionality";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void PlaceOrderDDTTest(String Username, String Password, String Type, String Firstname, String Lastname, String Postalcode, String ExpectedMessage) throws InterruptedException {

		// Step 1: Login
		LoginPage001 login = new LoginPage001(driver);
		login.LoginUsername(Username);
		login.LoginPassword(Password);
		login.ClickLoginButton();
		Thread.sleep(3000); // Let page load

		CartPage002 cart =  new CartPage002(driver);
		cart.selectProduct();
		cart.clickCartButton();
		cart.clickremovebutton();
		cart.ClickCheckoutbutton();
		
		// Step 4: Click Place Order
		PlaceOrderPage003 orderPage = new PlaceOrderPage003(driver);

		// Step 5: Fill details and purchase
		orderPage.enterPurchaseDetails(Firstname, Lastname, Postalcode);
		orderPage.continueButton();
		orderPage.validatePlaceOrder(Type, ExpectedMessage);
	}
}