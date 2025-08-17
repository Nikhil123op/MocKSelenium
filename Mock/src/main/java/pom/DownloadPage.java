package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DownloadPage {


	public DownloadPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	
 @FindBy(xpath="//a[contains(@data-lbl,'lightbox-open-jdk-17.0.16_linux-aarch64_bin.rpm')]")
		private WebElement checkbox ;
   public WebElement getcheckbox() {
		return checkbox;
	}
 //a[@class='download-file icn-lock']
   
   @FindBy(xpath="//a[@class='download-file icn-lock']")
	private WebElement downloadbtn ;
public WebElement getdownloadbtn() {
	return downloadbtn;
}
   
}
