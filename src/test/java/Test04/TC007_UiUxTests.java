package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage003;
import Pages03.UiUxPage009;

public class TC007_UiUxTests extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "UiUxFunctionalityData";
		testName = "UiUx Test";
		testDescription = "Validate UiUxTests";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void UiUxDDTTest(String Username, String Password, String Type) throws InterruptedException {

		// Step 1: Login (if needed for the scenario)
		if (Username != null && !Username.isEmpty()) {
			LoginPage003 login = new LoginPage003(driver);
			login.ClickLoginButton().waitForLoginModalToAppear().LoginUsername(Username).LoginPassword(Password)
					.ClickSubmitButton();
			Thread.sleep(2000);
		}

		// Only calling the unified method!
		UiUxPage009 UiUx = new UiUxPage009(driver);
		UiUx.validateUiUxFunctionality(Type);
	}
}