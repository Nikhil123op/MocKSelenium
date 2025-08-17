package seleniumproject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pom.DownloadPage;
import utilities.JSExecutorClickutity;

public class JSExecutorClickTest {

	@Test
   public void clickUsingJs() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.oracle.com/java/technologies/downloads/?er=221886");
		JSExecutorClickutity jse1= new JSExecutorClickutity(driver);
		jse1.jsScrollToTop();
		Thread.sleep(3000);
		WebElement checkbox = driver.findElement(By.xpath("//a[contains(@data-lbl,'lightbox-open-jdk-17.0.16_linux-aarch64_bin.rpm')]"));
		jse1.jsClick(checkbox);
		WebElement downloadbtn = driver.findElement(By.xpath("//a[@class='download-file icn-lock']"));
		
		jse1.jsClick(downloadbtn);
		driver.quit();
	}
	
}