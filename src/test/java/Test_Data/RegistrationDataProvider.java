package Test_Data;
import org.testng.annotations.DataProvider;

public class RegistrationDataProvider {

	@DataProvider(name = "registrationData")
	public static Object[][] registrationData() {
		return new Object[][]{

			// =================== Positive Test Case ===================
			{"Alice", "Smith", "789 Blvd", "Chicago", "IL", "60601", "7777777777", "112233445", "Alice1", "Pass@123", "Pass@123", "Welcome sanityUser1"},
			{"Jane", "Doe", "456 Road", "Los Angeles", "CA", "90001", "8888888888", "987654321", "Jane2", "Pass@123", "Pass@123", "Welcome smokeUser2"},


			// =================== Negative Test Cases ===================
			// Missing mandatory fields (first name empty)
			{"", "Smith", "123 St", "NY", "NY", "10001", "9999999999", "123456789", "user1", "pass123", "pass123", "First name is required"},
			{"Bob", "", "456 Ave", "NY", "NY", "10001", "9999999999", "987654321", "user2", "pass123", "pass123", "Last name is required"},
			{"Charlie", "Brown", "", "NY", "NY", "10001", "9999999999", "123123123", "user3", "pass123", "pass123", "Address is required"},
			{"David", "Lee", "789 Rd", "", "NY", "10001", "9999999999", "321321321", "user4", "pass123", "pass123", "City is required"},
			{"Eve", "White", "101 St", "NY", "", "10001", "9999999999", "456456456", "user5", "pass123", "pass123", "State is required"},
			{"Frank", "Black", "202 Ave", "NY", "NY", "", "9999999999", "789789789", "user6", "pass123", "pass123", "Zip Code is required"},
			{"Hank", "Blue", "404 Rd", "NY", "NY", "10001","","545454545", "user7", "pass123","pass123", "Phone number is required"},
			{"Hannah", "Blue", "414 Rd", "NY", "NY", "10051", "9999998889", "544544545", "", "pass123", "pass123", "Username is required"},

			// Duplicate username
			{"Alice", "Smith", "789 Blvd", "Chicago", "IL", "60601", "7777777777", "112233445", "Alice1", "Pass@123", "Pass@123", "Username already exists"},
			// Password mismatch (simulate in test)
			{"Ivy", "Yellow", "505 St", "NY", "NY", "10001", "8888888888", "555555555", "user10", "pass123", "Pass234", "Passwords did not match"},

		};
	}
}

