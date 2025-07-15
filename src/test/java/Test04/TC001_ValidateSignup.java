package Test04;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Base02.ProjectSpecificationMethods;
import Pages03.HomePage001;
import Pages03.SignupPage002;

//Verify user sign-up with unique credentials
//Scenario: User signs up using a new username and password.yy
//Expected: Success alert saying "Sign up successful."

public class TC001_ValidateSignup extends ProjectSpecificationMethods {

	@BeforeTest

	public void setup() throws IOException {

		// readFrompropFile("SignupTestData");
		ExcelsheetName = "SignupTestData";

		testName = "Signup Test";
		testDescription = "ValidateSignup";
		testAuthor = "Jameel";
		testCategory = "Smoke Testing";
	}

	@Test(dataProvider = "excelRead")

	public void SignupTest(String Username, String Password, String Type, String ExpectedMessage)
			throws InterruptedException {

		HomePage001 home = new HomePage001(driver);

		if (Type.equals("SignupButtonVisible") || Type.equals("SignupButtonClickable")) {
			home.validateHomePageSignupFunctionality(Type);
		} else {
			// Click and verify sign-up modal opens
			home.clicksignup();

			SignupPage002 signup = new SignupPage002(driver);

			signup.waitForSignupModalToAppear();
			signup.enterSignUpUsername(Username);
			signup.enterSignUppassword(Password);
			signup.ClickSignupButton();

			signup.validateSignupFunctionality(Type, ExpectedMessage);
		}
	}
}
