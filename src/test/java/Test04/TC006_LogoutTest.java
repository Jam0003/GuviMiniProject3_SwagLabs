package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage003;
import Pages03.LogOutPage008;

public class TC006_LogoutTest extends ProjectSpecificationMethods {

	@BeforeTest
	public void setup() {
		ExcelsheetName = "LogoutFunctionalityData";
		testName = "LogoutTest Test";
		testDescription = "Validate LogoutTest";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")
	public void LogoutDDTTest(String Username, String Password, String Type, String ExpectedMessage)
			throws InterruptedException {

		// Step 1: Login
		LoginPage003 login = new LoginPage003(driver);
		login.ClickLoginButton().waitForLoginModalToAppear().LoginUsername(Username).LoginPassword(Password)
				.ClickSubmitButton();

		Thread.sleep(2000);

		// Only calling the unified method!
		LogOutPage008 logout = new LogOutPage008(driver);
		logout.verifyLogOutVisible();
		logout.validateLogoutFunctionality(Type, ExpectedMessage);
	}
}