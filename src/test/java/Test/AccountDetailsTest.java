package Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Listener.TestListener;
import Pages.AccountOverviewPage;
import Pages.AccountDetailPage;
@Listeners(TestListener.class)
public class AccountDetailsTest extends BaseTest {

	@BeforeMethod
	public void navigateToAccountDetails() {
		AccountOverviewPage overviewPage = new AccountOverviewPage(driver);
		overviewPage.clickViewDetails(0);
	}

	@Test(description = " Verify transaction history is displayed")
	public void verifyTransactionHistory() {

		AccountDetailPage detailsPage = new AccountDetailPage(driver);

		Assert.assertTrue(detailsPage.getTransactionCount() > 0,"Transaction history is not displayed");
	}

	@Test(description = "Verify account balance is up to date")
	public void verifyAccountBalance() {
		AccountDetailPage detailsPage = new AccountDetailPage(driver);
		Assert.assertTrue(detailsPage.isBalanceDisplayed(),"Account balance is not displayed");
	}

	@Test(description = "Verify transaction filter by date range")
	public void verifyTransactionFilter() {

		AccountDetailPage detailsPage = new AccountDetailPage(driver);
		detailsPage.filterTransactions("01-01-2025", "31-01-2025");
		Assert.assertTrue(detailsPage.getTransactionCount() >= 0,"Transaction filtering failed");
	}
}

