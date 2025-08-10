package Test04;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage001;
import Pages03.LogOutPage006;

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
	public void LogoutDDTTest(String Username, String Password, String Type) throws InterruptedException {
		
		// Step 1: Login
		LoginPage001 login = new LoginPage001(driver);
		login.LoginUsername(Username);
		login.LoginPassword(Password);
		login.ClickLoginButton();

		Thread.sleep(2000);

	
		LogOutPage006 logout = new LogOutPage006(driver);
		logout.verifyLogOutVisible();
		logout.validateLogoutFunctionality(Type);
	}
}