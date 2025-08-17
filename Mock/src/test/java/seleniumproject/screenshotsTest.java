package seleniumproject;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import utilities.ScreenshotUtil;

public class screenshotsTest {

@Test
public void screenshotutil() throws IOException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.navigate().to("https://www.selenium.dev/");
	
	ScreenshotUtil ss=new ScreenshotUtil(driver);
	
	WebElement logo= driver.findElement(By.xpath("//*[local-name()='svg' and @id='Layer_1']"));
	ss.takeScreen(logo);
	

	driver.quit();
	
	
}
	
}
