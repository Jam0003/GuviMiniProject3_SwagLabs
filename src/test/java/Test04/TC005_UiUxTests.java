package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage001;
import Pages03.UiUxPage005;

public class TC005_UiUxTests extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "UiUxTestData";
		testName = "UI/UX Validation Test";
		testDescription = "Validate UI/UX elements and design consistency";
		testAuthor = "Jameel";
		testCategory = "UI/UX Testing";
	}

	@Test(dataProvider = "excelRead")
	public void UiUxValidationTest(String Username, String Password, String Type) throws InterruptedException {
		
		System.out.println("DEBUG: Starting UI/UX test with Username=" + Username + ", Type=" + Type);

		// Step 1: Login to access the product inventory page
		LoginPage001 login = new LoginPage001(driver);
		login.LoginUsername(Username).LoginPassword(Password).ClickLoginButton();

		Thread.sleep(2000);
		System.out.println("DEBUG: Login completed, proceeding with UI/UX validation");

		// Step 2: Perform UI/UX validation
		UiUxPage005 uiUx = new UiUxPage005(driver);
		uiUx.validateUiUxFunctionality(Type);
		
		System.out.println("DEBUG: UI/UX validation completed successfully for Type: " + Type);
	}
}