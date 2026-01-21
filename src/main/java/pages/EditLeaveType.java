package pages;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

public class EditLeaveType extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy(xpath="(//input[@class='components-Input-input--VrbmUCOo'])[1]")
	private WebElement LeaveNameTextbox;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement LeaveSavetButton;
	
	public EditLeaveType(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver,this);
	}
	
	public void EditLaveTypeMethod() throws InterruptedException, IOException
	{
//		wait.until(ExpectedConditions.elementToBeClickable(LeaveNameTextbox));
//		js.executeScript("arguments[0].click()", LeaveNameTextbox);
	//	WorkNameTextbox.click();
		waitElementClickable(driver, LeaveNameTextbox);
		javascriptClick(driver, LeaveNameTextbox);
//		Thread.sleep(2000);
//		LeaveNameTextbox.sendKeys(Keys.CONTROL,"a");
//		Thread.sleep(2000);
//		LeaveNameTextbox.sendKeys(Keys.DELETE);
		clearDeleteWithoutAssert(LeaveNameTextbox, driver);
		Thread.sleep(2000);
		LeaveNameTextbox.sendKeys(ExcelLibrary.getStringValueFromCell("leave", 1, 0));
		
		LeaveSavetButton.click();
	}
}
