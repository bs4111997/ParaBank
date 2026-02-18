package Test;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Listener.TestListener;
import Pages.LoginPage;
import Pages.AccountOverviewPage;
import Pages.LogoutPage;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

	private LoginPage loginPage;
	private AccountOverviewPage accountsPage;
	private LogoutPage logoutPage;

	// ------------------ Positive Login ------------------
	@Test(description = "Verify login with valid username/password")
	public void verifyLoginWithValidCredentials() {
		loginPage = new LoginPage(driver);

		// Get credentials from config
		String username = props.getProperty("username");
		String password = props.getProperty("password");

		loginPage.loginAs(username, password);

		Assert.assertTrue(loginPage.isLoginSuccessful(),
				"Login failed with valid credentials");
	}

	// ------------------ Negative Login ------------------
	@Test(description = "Verify login fails with invalid credentials")
	public void verifyLoginWithInvalidCredentials() {
		loginPage = new LoginPage(driver);
		loginPage.loginAs("Sia", "demo"); // Hardcoded invalid user

		Assert.assertTrue(loginPage.isLoginErrorDisplayed(),
				"Error message not displayed for invalid login");
		System.out.println("Login Error Message: " + loginPage.getLoginErrorMessage());
	}

	// ------------------ Session Timeout ------------------
	@Test(description = "Verify session timeout logs user out")
	public void verifySessionTimeout() throws InterruptedException {
		loginPage = new LoginPage(driver);

		// Login with config credentials
		String username = props.getProperty("username");
		String password = props.getProperty("password");
		loginPage.loginAs(username, password);

		accountsPage = new AccountOverviewPage(driver);
		Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(),
				"Login failed, cannot test session timeout");

		// Simulate inactivity (15 minutes)
		Thread.sleep(15 * 60 * 1000); // 15 minutes

		// After session timeout, user should be logged out
		Assert.assertTrue(loginPage.isLoginPageDisplayed(),
				"User was not logged out after session timeout");
	}

	// ------------------ Manual Logout ------------------
	@Test(description = "Verify manual logout works")
	public void verifyManualLogout() {
		loginPage = new LoginPage(driver);

		// Login with config credentials
		String username = props.getProperty("username");
		String password = props.getProperty("password");
		loginPage.loginAs(username, password);

		accountsPage = new AccountOverviewPage(driver);
		Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(),
				"Login failed, cannot test logout");

		logoutPage = new LogoutPage(driver);
		logoutPage.clickLogout();

		Assert.assertTrue(loginPage.isLoginPageDisplayed(),
				"User should be redirected to login page after logout");
	}

	// ------------------ Logout after every test ------------------
	@AfterMethod
	public void logoutAfterTest() {
		try {
			if (accountsPage == null) {
				accountsPage = new AccountOverviewPage(driver);
			}
			logoutPage = new LogoutPage(driver);
			logoutPage.clickLogout();
		} catch (Exception e) {
			System.out.println("No active session to logout or already logged out.");
		}
	}
}

