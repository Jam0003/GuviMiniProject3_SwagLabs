package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.CartPage002;
import Pages03.LoginPage001;

public class TC002_CartFunctionalityTest extends ProjectSpecificationMethods {


	@BeforeTest
	public void setup() {
		ExcelsheetName = "CartFunctionalityData";
		testName = "PlaceOrderFunctionality Test";
		testDescription = "Validate PlaceOrderFunctionality";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void CartFunctionalityTest(String Username, String Password) throws InterruptedException {


		// Step 1: Login
		LoginPage001 login = new LoginPage001(driver);
		login.LoginUsername(Username);
		login.LoginPassword(Password);
		login.ClickLoginButton();
		Thread.sleep(3000); // Let page load


		// Step 2: Go to cart and validate
		CartPage002 cart =  new CartPage002(driver);
		cart.selectProduct();
		cart.clickCartButton();
		cart.clickremovebutton();
		
	}
}