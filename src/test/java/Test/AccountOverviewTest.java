package Test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Listener.TestListener;

import org.testng.Assert;
import Pages.AccountOverviewPage;
@Listeners(TestListener.class)
public class AccountOverviewTest extends BaseTest {

	@Test(description ="Verify Account Overview page")
	public void verifyAccountOverview() {

		AccountOverviewPage overviewPage = new AccountOverviewPage(driver);

		// Verify at least one account is displayed
		Assert.assertTrue(
				overviewPage.getAccountCount() > 0,
				"No accounts are displayed"
				);

		// Verify account number, type and balance are shown
		Assert.assertTrue(overviewPage.isAccountDetailsDisplayed(),"Account number, type or balance is missing");
	}

	@Test(description = "Verify View Details link is available")
	public void verifyViewDetailsLink() {

		AccountOverviewPage overviewPage = new AccountOverviewPage(driver);

		Assert.assertTrue(overviewPage.isViewDetailsLinkPresent(),"View Details link is not present for accounts");
	}
}

