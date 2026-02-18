package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgetInfoPage extends BasePage {

    public ForgetInfoPage(WebDriver driver) {
        super(driver);
    }

 // ------------------- Locators -------------------
    @FindBy(id = "firstName")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "address.street")
    private WebElement addressField;

    @FindBy(id = "address.city")
    private WebElement cityField;

    @FindBy(id = "address.state")
    private WebElement stateField;

    @FindBy(id = "address.zipCode")
    private WebElement zipCodeField;

    @FindBy(id = "ssn")
    private WebElement ssnField;

    @FindBy(xpath = "//input[@value='Find My Login Info']")
    private WebElement findLoginInfoButton;

    @FindBy(css = "#rightPanel p")
    private WebElement confirmationMessage;

    // ------------------- Actions -------------------

    public void submitForgotLoginInfo(String firstName, String lastName, String address,
                                      String city, String state, String zipCode, String ssn) {
        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        addressField.sendKeys(address);
        cityField.sendKeys(city);
        stateField.sendKeys(state);
        zipCodeField.sendKeys(zipCode);
        ssnField.sendKeys(ssn);

        findLoginInfoButton.click();
    }

    // ------------------- Validations -------------------

    public boolean isConfirmationDisplayed() {
        try {
            return confirmationMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}