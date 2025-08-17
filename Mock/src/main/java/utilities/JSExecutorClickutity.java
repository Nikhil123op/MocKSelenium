package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSExecutorClickutity {
	

	WebDriver driver;
	

	public JSExecutorClickutity(WebDriver driver) {
		this.driver = driver;

	}


	public void jsClick(WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		
		
	}

	public void jsScrollToTop() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0,2400);");
	}

	

}
