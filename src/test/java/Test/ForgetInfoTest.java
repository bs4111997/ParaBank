package Test;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.ForgetInfoPage;
import Listener.TestListener;

@Listeners(TestListener.class)
public class ForgetInfoTest extends BaseTest {

	//  Forgot Login Info 
	@Test(priority = 1, description = "Retrieve username/password via forgot login info")
	public void verifyForgotLoginInfo() {
		// Go to login page
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickForgotLoginInfo();

		// Fill in the forgot login info form
		ForgetInfoPage forgetPage = new ForgetInfoPage(driver);
		forgetPage.submitForgotLoginInfo(
				"John",          // firstName
				"Doe",           // lastName
				"123 Main St",   // address
				"New York",      // city
				"NY",            // state
				"10001",         // zipCode
				"123456789"    // SSN
				);

		// Validate that confirmation is displayed
		Assert.assertTrue(forgetPage.isConfirmationDisplayed(),"Forgot login info confirmation was not displayed");
	}

	// Invalid Data
	@Test(priority = 2, description = "Submit forgot login info with invalid/empty data")
	public void verifyForgotLoginInfoWithInvalidData() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickForgotLoginInfo();

		ForgetInfoPage forgetPage = new ForgetInfoPage(driver);
		forgetPage.submitForgotLoginInfo(
				"", "", "", "", "", "", ""  // all empty fields
				);

		// Typically, the application shows an error or does not show confirmation
		Assert.assertFalse(forgetPage.isConfirmationDisplayed(),"Confirmation should not be displayed with empty/invalid data");
	}
}
