package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage001;
import Pages03.ProductCategoryPage004;

public class TC004_ProductCategoryFunctions extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "ProductCategoryData";
		testName = "ProductCategoryFunctions Test";
		testDescription = "Validate ProductCategoryFunctions";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void ProductCategoryDDTTest(String Username, String Password, String Type, String ProductName) throws InterruptedException {

		// Step 1: Login
		LoginPage001 login = new LoginPage001(driver);
		login.LoginUsername(Username);
		login.LoginPassword(Password);
		login.ClickLoginButton();
		Thread.sleep(3000); 
		
		// Step 2: Navigation Check
		ProductCategoryPage004 navigate = new ProductCategoryPage004(driver);
		navigate.validateProductCategoryFunctionality(Type, ProductName);
		
	}
}