package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class ScreenshotUtil {
	WebDriver driver ;
	

	

		public ScreenshotUtil(WebDriver driver) {
		this.driver = driver;
		}

		public void takeScreen(WebElement element) throws IOException {
		File src = element.getScreenshotAs(OutputType.FILE);
			File dest = new File("C:\\Users\\nikhi\\Selenium_2\\Mock\\src\\test\\java\\seleniumproject\\screenshots.png");
			Files.copy(src, dest);
		}

}
