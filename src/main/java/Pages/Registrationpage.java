package Pages;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy; 

/**
 * Page Object for ParaBank Registration Page
 * Covers 1: User registration
 * Covers 2: Username uniqueness & password validation
 * Covers 3: Display success/error messages
 */
public class Registrationpage extends BasePage {

	public Registrationpage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(id = "customer.firstName")
	private WebElement firstName;
	@FindBy(id = "customer.lastName") 
	private WebElement lastName;
	@FindBy(id = "customer.address.street") 
	private WebElement address;
	@FindBy(id = "customer.address.city") 
	private WebElement city;
	@FindBy(id = "customer.address.state") 
	private WebElement state;
	@FindBy(id = "customer.address.zipCode") 
	private WebElement zipCode;
	@FindBy(id = "customer.phoneNumber") 
	private WebElement phone;
	@FindBy(id = "customer.ssn") 
	private WebElement ssn;
	@FindBy(id = "customer.username") 
	private WebElement username;
	@FindBy(id = "customer.password") 
	private WebElement password;
	@FindBy(id = "repeatedPassword") 
	private WebElement confirmPassword;
	@FindBy(xpath = "//input[@value='Register']") 
	private WebElement registerButton;
	@FindBy(xpath = "//h1[contains(text(),'Welcome')]") 
	private WebElement successMessage;
	@FindBy(css = ".error") 
	private List<WebElement> errorMessages;



	// ------------------- Field Actions -------------------
	private void enterText(WebElement element, String value) {
		waitForVisibility(element);
		element.clear();
		element.sendKeys(value);
	}

	public void enterFirstName(String value) { 
		enterText(firstName, value); }
	public void enterLastName(String value) { 
		enterText(lastName, value); }
	public void enterAddress(String value) { 
		enterText(address, value); }
	public void enterCity(String value) { 
		enterText(city, value); }
	public void enterState(String value) { 
		enterText(state, value); }
	public void enterZipCode(String value) { 
		enterText(zipCode, value); }
	public void enterPhone(String value) { 
		enterText(phone, value); }
	public void enterSSN(String value) { 
		enterText(ssn, value); }
	public void enterUsername(String value) { 
		enterText(username, value); }
	public void enterPassword(String value) { 
		enterText(password, value); }
	public void enterConfirmPassword(String value) {
		enterText(confirmPassword, value); }

	public void clickRegister() {
		waitForClickability(registerButton);
		scrollIntoView(registerButton);
		registerButton.click();
	}
	public void registerUser(String fName, String lName, String addr,
			String cityName, String stateName, String zip,
			String phoneNumber, String ssnNumber,
			String user, String pass, String confirmPass) {

		enterFirstName(fName);
		enterLastName(lName);
		enterAddress(addr);
		enterCity(cityName);
		enterState(stateName);
		enterZipCode(zip);
		enterPhone(phoneNumber);
		enterSSN(ssnNumber);
		enterUsername(user);
		enterPassword(pass);
		enterConfirmPassword(confirmPass);
		clickRegister();
	}
	//Get success message text

	public String getRegistrationResultMessage() {
		try {
			if (successMessage.isDisplayed()) {
				return successMessage.getText().trim();
			}
		} catch (Exception ignored) {}

		if (errorMessages != null && !errorMessages.isEmpty()) {
			StringBuilder sb = new StringBuilder();
			for (WebElement e : errorMessages) {
				String text = e.getText().trim();
				if (!text.isEmpty()) {
					if (sb.length() > 0) sb.append(" | ");
					sb.append(text);
				}
			}
			return sb.toString();
		}

		return "No message displayed";
	}
}