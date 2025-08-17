package seleniumproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pom.DownloadPage;

public class javascriptpom {

	@Test
	public void oracle() throws InterruptedException{
	
		//public static void main(String[] args) throws InterruptedException 
		
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.location='https://www.oracle.com/in/java/technologies/downloads/';");
		jse.executeScript("window.scrollBy(0,2400);");
	//	WebElement checkbox = driver.findElement(By.xpath("//a[contains(@data-lbl,'lightbox-open-jdk-17.0.15_linux-aarch64_bin.tar.gz')]"));
		DownloadPage first = new DownloadPage(driver);
		WebElement  checkbox=first.getcheckbox();
		jse.executeScript("arguments[0].click();",checkbox);
		//WebElement downloadbtn = driver.findElement(By.xpath("//a[@class='download-file icn-lock']"));
		 WebElement downloadbtn=first.getdownloadbtn();
		jse.executeScript("arguments[0].click();",downloadbtn);
		Thread.sleep(5000);
		driver.quit();
}

}
