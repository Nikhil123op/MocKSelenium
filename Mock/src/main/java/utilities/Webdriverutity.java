package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Webdriverutity {

	WebDriver driver ;
	WebDriverWait waits;

	

		public  Webdriverutity(WebDriver driver) {
		this.driver = driver;
	
		this.waits = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
		
		public void waitForElementVisible(By locator) {
	        new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public void switchToAlertAndAccept() {
	        driver.switchTo().alert().accept();
	    }

	    public void switchToWindow(int index) {
	        driver.switchTo().window(driver.getWindowHandles().toArray()[index].toString());
	    }
	
}
