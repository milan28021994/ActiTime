package pages;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

public class CustomerDetails extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy(xpath="(//div[@class='nameLabel'])[1]")
	private WebElement customerNameTextbox;
	
	@FindBy(xpath="(//input[@placeholder='Enter Customer Name'])[1]")
	private WebElement customerNameInput;
	
	@FindBy(xpath="(//div[@class='actionButton'])[1]")
	private WebElement actionButton;
	
	@FindBy(xpath="(//div[@class='deleteButton'])[1]")
	private WebElement deleteButton;
	
	@FindBy(xpath="(//span[@class='submitTitle buttonTitle'])[1]")
	private WebElement deletePermanentlyButton;

	public CustomerDetails(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		this.js=(JavascriptExecutor)driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public void CustomerNameTextbox() throws IOException
	{
	//	wait.until(ExpectedConditions.elementToBeClickable(customerNameTextbox));
		waitElementClickable(driver, customerNameTextbox);
		javascriptClick(driver, customerNameTextbox);

	//	js.executeScript("arguments[0].click()", customerNameTextbox);
		
	//	wait.until(ExpectedConditions.visibilityOf(customerNameInput));
		waitElementVisibility(driver, customerNameInput);
		customerNameInput.clear();
		customerNameInput.sendKeys(ExcelLibrary.getStringValueFromCell("customer", 1, 0));
		customerNameInput.sendKeys(Keys.ENTER);
		
	}
	
	public void CustomerDelete()
	{
		
/*//		wait.until(ExpectedConditions.elementToBeClickable(actionButton));
//		js.executeScript("arguments[0].click()", actionButton);
//		wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
//		js.executeScript("arguments[0].click()", deleteButton);
//		wait.until(ExpectedConditions.elementToBeClickable(deletePermanentlyButton));
//		js.executeScript("arguments[0].click()", deletePermanentlyButton);
*///		
		waitElementClickable(driver, actionButton);
		javascriptClick(driver, actionButton);
		
		waitElementClickable(driver, deleteButton);
		javascriptClick(driver, deleteButton);
		
		waitElementClickable(driver, deletePermanentlyButton);
		javascriptClick(driver, deletePermanentlyButton);
		
//	
		
	}
}
