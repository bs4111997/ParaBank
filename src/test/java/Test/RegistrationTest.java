package Test;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Listener.TestListener;
import Pages.Registrationpage;
import Test_Data.RegistrationDataProvider;

@Listeners(TestListener.class)
public class RegistrationTest extends BaseTest {

	private Registrationpage registrationPage;

	@Test(dataProvider = "registrationData",dataProviderClass = RegistrationDataProvider.class)
	public void verifyRegistration(String firstName, String lastName, String address,String city, String state, String zip,String phone, String ssn,
			String username, String password,String confirmPassword, String expectedMessage) {

		registrationPage = new Registrationpage(driver);

		driver.get(props.getProperty("Register_URL"));

		// Perform registration using Page Object
		registrationPage.registerUser(firstName, lastName, address, city, state, zip,phone, ssn, username, password, confirmPassword);

		// Get actual result
		String actualMessage = registrationPage.getRegistrationResultMessage();
		System.out.println("Registration Result: " + actualMessage);

		// Assert message matches expected result to positive and negative scenarios
		Assert.assertTrue(actualMessage.contains(expectedMessage),"Expected message not displayed. Actual: " + actualMessage);
	}
}    



