package Test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.LogoutPage;
import Pages.AccountOverviewPage;
import Listener.TestListener;

@Listeners(TestListener.class)
public class LogoutTest extends BaseTest {

	// Successful Logout
	@Test(priority = 1)
	public void verifySuccessfulLogout() {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginAs("john", "demo");

		AccountOverviewPage accountsPage =
				new AccountOverviewPage(driver);

		Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(),"Login failed – cannot test logout");

		new LogoutPage(driver).clickLogout();

		Assert.assertTrue(loginPage.isLoginPageDisplayed(),"User should be redirected to login page after logout");
	}

	// Session Invalid After Logout
	@Test(priority = 2)
	public void verifySessionInvalidAfterLogout() {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginAs("john", "demo");

		new LogoutPage(driver).clickLogout();

		// Try accessing protected page using browser back
		driver.navigate().back();

		Assert.assertTrue(loginPage.isLoginPageDisplayed(),"User should not access protected pages after logout");
	}

	// Logout Without Login
	@Test(priority = 3)
	public void verifyLogoutWithoutLogin() {

		// Directly hitting logout URL
		driver.get("https://parabank.parasoft.com/parabank/logout.htm");

		LoginPage loginPage = new LoginPage(driver);

		Assert.assertTrue(loginPage.isLoginPageDisplayed(),"Unauthenticated logout should redirect to login page");
	}

	// Multiple Logout Clicks
	@Test(priority = 4)
	public void verifyMultipleLogoutClicks() {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginAs("john", "demo");

		LogoutPage logoutPage = new LogoutPage(driver);

		logoutPage.clickLogout();

		// Attempt logout again
		try {
			logoutPage.clickLogout();
		} catch (Exception e) {
			// Expected behavior: logout link should not be available
		}

		Assert.assertTrue(loginPage.isLoginPageDisplayed(),"Application should handle multiple logout attempts safely");
	}
}
