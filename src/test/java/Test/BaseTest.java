package Test;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import utilities.Read_Properties_File;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	protected static WebDriver driver;
	protected static Properties props;

	@BeforeSuite
	public void setUpSuite() throws IOException, MalformedURLException {

		// Load properties
		props = Read_Properties_File.read_Properties();

		// AFE default = local
		String executionMode = props.getProperty("executionMode", "local");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");

		if ("grid".equalsIgnoreCase(executionMode)) {

			String gridURL = props.getProperty("gridURL");

			if (gridURL == null || gridURL.isEmpty()) {
				throw new RuntimeException("gridURL is missing in config.properties");
			}

			driver = new RemoteWebDriver(new URL(gridURL), options);

		} else {

			// Local execution
			WebDriverManager.chromedriver().setup();
			driver = new org.openqa.selenium.chrome.ChromeDriver(options);
		}

		// Browser configuration
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		// Navigate to application
		String baseUrl = props.getProperty("Base_URL");
		if (baseUrl == null) {
			throw new RuntimeException("Base_URL is missing in config.properties");
		}

		driver.get(baseUrl);
	}

	@AfterSuite(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public static WebDriver getDriver() {
		return driver;
	}
}
