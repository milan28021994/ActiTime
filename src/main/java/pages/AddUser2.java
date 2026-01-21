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

public class AddUser2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy(xpath="(//input[@class='firstNameField inputFieldWithPlaceholder'])[2]")
	private WebElement FirstNameInput;

	@FindBy(xpath="(//input[@class='lastNameField inputFieldWithPlaceholder'])[2]")
	private WebElement LastNameInput;

	@FindBy(xpath="(//input[@class='emailField inputFieldWithPlaceholder'])[2]")
	private WebElement EmailInput;

	@FindBy(xpath="//div[text()='Save & Send Invitation']")
	private WebElement SaveAndSendButton;

	@FindBy(xpath="(//span[text()='Close'])[1]")
	private WebElement CloseAddUserButton;

	
	public AddUser2(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		PageFactory.initElements(driver,this);
	}
	
	public void AddUserMethod() throws IOException
	{
		
//		wait.until(ExpectedConditions.elementToBeClickable(FirstNameInput));
//		Thread.sleep(2000);
		waitElementClickable(driver, FirstNameInput);
		FirstNameInput.sendKeys(ExcelLibrary.getStringValueFromCell("user", 0, 0));
//		wait.until(ExpectedConditions.elementToBeClickable(LastNameInput));
//		Thread.sleep(2000);
		waitElementClickable(driver, LastNameInput);
		LastNameInput.sendKeys(ExcelLibrary.getStringValueFromCell("user", 1, 0));
//		wait.until(ExpectedConditions.elementToBeClickable(EmailInput));
//		Thread.sleep(2000);
		waitElementClickable(driver, EmailInput);
		EmailInput.sendKeys(ExcelLibrary.getStringValueFromCell("user", 2, 0));
//		wait.until(ExpectedConditions.visibilityOf(SaveAndSendButton));
//		Thread.sleep(2000);
		waitElementVisibility(driver, SaveAndSendButton);
		SaveAndSendButton.click();
//		wait.until(ExpectedConditions.visibilityOf(CloseAddUserButton));
//		Thread.sleep(4000);
		waitElementVisibility(driver, CloseAddUserButton);
		CloseAddUserButton.click();
	}
}
