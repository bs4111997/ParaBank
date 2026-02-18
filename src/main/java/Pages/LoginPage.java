package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@value='Log In']")
    private WebElement loginButton;

    @FindBy(css = ".error")
    private WebElement loginErrorMessage;

    @FindBy(linkText = "Forgot login info?")
    private WebElement forgotLoginInfoLink;
    @FindBy(linkText = "Log Out")
    private WebElement logoutLink;

    // ---------- Actions ----------

    public void loginAs(String username, String password) {
        waitForVisibility(usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);

        passwordField.clear();
        passwordField.sendKeys(password);

        waitForClickability(loginButton);
        loginButton.click();
    }

    public void clickForgotLoginInfo() {
        waitForClickability(forgotLoginInfoLink);
        forgotLoginInfoLink.click();
    }

    // ---------- Validations ----------

    public boolean isLoginSuccessful() {
        try {
            waitForVisibility(logoutLink);
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isLoginErrorDisplayed() {
        try {
            waitForVisibility(loginErrorMessage);
            return loginErrorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoginErrorMessage() {
        return loginErrorMessage.getText();
    }

    public boolean isLoginPageDisplayed() {
        return loginButton.isDisplayed();
    }
}
