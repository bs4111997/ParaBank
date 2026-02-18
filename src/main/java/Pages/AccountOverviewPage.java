package Pages;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * ParaBank – Accounts Overview Page
 *
 * Used for:
 *  - Login success validation (REQ-UM-004)
 *  - Session timeout verification (REQ-UM-006)
 *  - Account list validation (REQ-AM-001)
 */
public class AccountOverviewPage extends BasePage {

    public AccountOverviewPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Header / Panels ----------

    @FindBy(xpath = "//h1[contains(text(),'Accounts Overview')]")
    private WebElement accountsOverviewHeader;

    @FindBy(linkText = "Log Out")
    private WebElement logoutLink;

    @FindBy(id = "leftPanel")
    private WebElement leftNavigationPanel;

    // ---------- Accounts List ----------

    @FindBy(css = ".account-row")
    private List<WebElement> accountRows;

    @FindBy(css = ".account-number")
    private List<WebElement> accountNumbers;

    @FindBy(css = ".account-type")
    private List<WebElement> accountTypes;

    @FindBy(css = ".account-balance")
    private List<WebElement> accountBalances;

    @FindBy(linkText = "View Details")
    private List<WebElement> viewDetailsLinks;

    // ---------- Validations ----------

    /**
     * Confirms that user is on Accounts Overview page
     */
    public boolean isAccountsOverviewDisplayed() {
        try {
            waitForVisibility(accountsOverviewHeader);
            return accountsOverviewHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Confirms that navigation panel exists
     */
    public boolean isLeftPanelDisplayed() {
        try {
            waitForVisibility(leftNavigationPanel);
            return leftNavigationPanel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Banking-grade session timeout simulation
     * (timeout is reduced in test environment)
     */
    public void waitForSessionTimeout() {
        try {
            Thread.sleep(Duration.ofMinutes(1).toMillis()); // test env
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ---------- Actions ----------

    /**
     * Logout action (used for cleanup)
     */
    public void clickLogout() {
        waitForClickability(logoutLink);
        logoutLink.click();
    }

    // ---------- Account List Methods ----------

    public int getAccountCount() {
        return accountRows.size();
    }

    public boolean isAccountDetailsDisplayed() {
        return accountNumbers.size() > 0 &&
               accountTypes.size() > 0 &&
               accountBalances.size() > 0;
    }

    public void clickViewDetails(int index) {
        viewDetailsLinks.get(index).click();
    }

    public boolean isViewDetailsLinkPresent() {
        return viewDetailsLinks.size() > 0;
    }

    public String getAccountNumber(int index) {
        return accountNumbers.get(index).getText();
    }

    public String getAccountType(int index) {
        return accountTypes.get(index).getText();
    }

    public String getAccountBalance(int index) {
        return accountBalances.get(index).getText();
    }
}

