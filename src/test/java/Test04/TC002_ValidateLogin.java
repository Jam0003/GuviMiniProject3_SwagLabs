package Test04;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Base02.ProjectSpecificationMethods;
import Pages03.HomePage001;
import Pages03.LoginPage003;

//Verify login with valid credentials
//Scenario: User logs in with a registered email and correct password.
//Expected: User is redirected to the contact list page.

public class TC002_ValidateLogin extends ProjectSpecificationMethods {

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

		LoginPage003 login = new LoginPage003(driver);

		if (Type.equals("LoginButtonVisible")) {
			login.VisibleLoginButton();
		} else if (Type.equals("LoginButtonClickable")) {
			login.EnabledLoginButton();
		} else {
			login.ClickLoginButton();
			login.waitForLoginModalToAppear();
			login.LoginUsername(Username);
			login.LoginPassword(Password);
			login.ClickSubmitButton();
			login.validateLoginFunctionality(Type, ExpectedMessage);
		}
	}

}
