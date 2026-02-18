package Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountDetailPage extends BasePage {

    public AccountDetailPage(WebDriver driver) {
        super(driver);
    }

    // ---------------- Account Summary ----------------

    // REQ-AM-004: Account balance
    @FindBy(id = "accountBalance")
    private WebElement accountBalance;

    // ---------------- Transaction Table ----------------

    // REQ-AM-002: Transaction history rows
    @FindBy(css = "table#transactions tbody tr")
    private List<WebElement> transactionRows;

    // Columns (optional – for detailed validation)
    @FindBy(css = "table#transactions tbody tr td:nth-child(1)")
    private List<WebElement> transactionDates;

    @FindBy(css = "table#transactions tbody tr td:nth-child(2)")
    private List<WebElement> transactionDescriptions;

    @FindBy(css = "table#transactions tbody tr td:nth-child(3)")
    private List<WebElement> transactionAmounts;

    @FindBy(css = "table#transactions tbody tr td:nth-child(4)")
    private List<WebElement> transactionTypes;

    @FindBy(css = "table#transactions tbody tr td:nth-child(5)")
    private List<WebElement> runningBalances;

    // ---------------- Filters ----------------

    // REQ-AM-003: Filter transactions
    @FindBy(id = "fromDate")
    private WebElement fromDate;

    @FindBy(id = "toDate")
    private WebElement toDate;

    @FindBy(id = "filterBtn")
    private WebElement filterButton;

    // ---------------- Pagination (Optional) ----------------

    @FindBy(id = "nextPage")
    private WebElement nextPage;

    @FindBy(id = "prevPage")
    private WebElement prevPage;

    // ---------------- Page Actions ----------------

    // Verify balance is displayed
    public boolean isBalanceDisplayed() {
        return accountBalance.isDisplayed();
    }

    // Get account balance value
    public String getAccountBalance() {
        return accountBalance.getText();
    }

    // Get number of transactions
    public int getTransactionCount() {
        return transactionRows.size();
    }

    // Verify all transaction columns are present
    public boolean areTransactionColumnsDisplayed() {
        return transactionDates.size() > 0 &&
               transactionDescriptions.size() > 0 &&
               transactionAmounts.size() > 0 &&
               transactionTypes.size() > 0 &&
               runningBalances.size() > 0;
    }

    // Filter transactions by date range
    public void filterTransactions(String from, String to) {
        fromDate.clear();
        fromDate.sendKeys(from);
        toDate.clear();
        toDate.sendKeys(to);
        filterButton.click();
    }

    // Navigate pagination
    public void clickNextPage() {
        nextPage.click();
    }

    public void clickPreviousPage() {
        prevPage.click();
    }
}
