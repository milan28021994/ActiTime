package pages;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

public class EditWorkType extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy(xpath="//input[@name='title']")
	private WebElement WorkNameTextbox;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement SavetButton;
	
	public EditWorkType(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void EditWorkTypeMethod() throws InterruptedException, IOException
	{
		
		 // wait.until(ExpectedConditions.elementToBeClickable(WorkNameTextbox));
		waitElementClickable(driver, WorkNameTextbox);
		javascriptClick(driver, WorkNameTextbox);
//		  js.executeScript("arguments[0].click()", WorkNameTextbox); //
//		  WorkNameTextbox.click(); 
		
//		  Thread.sleep(2000);
//		  WorkNameTextbox.sendKeys(Keys.CONTROL,"a");
//
//		  Thread.sleep(2000);
//		  WorkNameTextbox.sendKeys(Keys.DELETE); 
//		  Thread.sleep(2000);
		  clearDeleteWithoutAssert(WorkNameTextbox, driver);
		  
		  WorkNameTextbox.sendKeys(ExcelLibrary.getStringValueFromCell("work", 1,0));
		 javascriptClick(driver, SavetButton); 
		//  SavetButton.click();
		 
		
		
	}
}
