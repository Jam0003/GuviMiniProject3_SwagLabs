package Test04;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Base02.ProjectSpecificationMethods;
import Pages03.LoginPage001;

//Verify login with valid credentials
//Scenario: User logs in with a registered email and correct password.
//Expected: User is redirected to the contact list page.

public class TC001_ValidateLogin extends ProjectSpecificationMethods {

	@BeforeTest

	public void setup() throws IOException {

		ExcelsheetName = "LoginTestData";
		testName = "Login Test";
		testDescription = "ValidateLogin";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")

	public void LoginTest(String Username, String Password, String Type, String ExpectedMessage)
			throws InterruptedException {

		LoginPage001 login = new LoginPage001(driver);

		if (Type.equals("LoginButtonVisible")) {
			login.VisibleLoginButton();
		} else if (Type.equals("LoginButtonClickable")) {
			login.EnabledLoginButton();
		} else {
			login.LoginUsername(Username);
			login.LoginPassword(Password);
			login.ClickLoginButton();
			login.validateLoginFunctionality(Type, ExpectedMessage);
		}
	}

}
