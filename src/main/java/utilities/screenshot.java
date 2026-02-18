package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshot {

	 public static String takeScreenshot(WebDriver driver, String testName) {
	       try {
		            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		            String path = System.getProperty("user.dir");
			        System.out.println(path);
		            FileHandler.copy(src, new File(path + "\\screenshot\\"+testName+".png"));
		        } catch (IOException e) {
		            System.out.println("Screenshot capture failed: " + e.getMessage());
		        }

				return testName;
		    }
		}


