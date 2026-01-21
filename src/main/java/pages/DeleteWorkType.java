package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteWorkType {
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	
	public DeleteWorkType(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver,this);
	}
}
