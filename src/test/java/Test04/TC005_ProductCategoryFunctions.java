package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage003;
import Pages03.ProductCategoryPage007;

public class TC005_ProductCategoryFunctions extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "ProductCategoryData";
		testName = "ProductCategoryFunctions Test";
		testDescription = "Validate ProductCategoryFunctions";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void ProductCategoryDDTTest(String Username, String Password, String Type, String Category,
			String ProductName, String ExpectedProducts, String ExpectedMessage) throws InterruptedException {

		// Step 1: Login
		LoginPage003 login = new LoginPage003(driver);
		login.ClickLoginButton().waitForLoginModalToAppear().LoginUsername(Username).LoginPassword(Password)
				.ClickSubmitButton();
		
	    // Handle any alert that may appear after login
	    handlePossibleAlert();

	

		Thread.sleep(2000);

		// Only calling the unified method!
		ProductCategoryPage007 productCategory = new ProductCategoryPage007(driver);
		productCategory.validateProductCategoryFunctionality(Type, Category, ProductName, ExpectedProducts,
				ExpectedMessage);
	}
}