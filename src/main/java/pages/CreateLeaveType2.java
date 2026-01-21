package pages;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

public class CreateLeaveType2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy(xpath="(//input[@class='components-Input-input--VrbmUCOo'])[1]")
	private WebElement EnterNameInput;

	@FindBy(xpath="//button[@class='components-ItemListPage-ItemFormContent-button--pt603hGY']")
	private WebElement SaveButton;

	@FindBy(xpath="//div[@class='components-DraggableList-items--D4RBEyNF']//div[@class='components-DraggableList-DraggableListItem-itemContainer--oHGyrzNS']")
	private List<WebElement> LeaveList;
	
	@FindBy(xpath="//span[text()='personal leavee']/../../../..")
	private WebElement LeaveName;
	
	@FindBy(xpath="//span[text()='personal leave']/../../../../../..//div[@class='components-ItemListPage-ItemActions-trigger--P344Z4vy']")
	private WebElement LeaveNameOption;
	
	@FindBy(xpath="(//span[@class='components-ItemListPage-ItemActions-ItemActionTrigger-actionLabel--fBi432Un'])[2]")
	private WebElement LeaveNameDeleteButton;
	
	@FindBy(xpath="//button[text()='OK, Delete']")
	private WebElement LeaveNameDeleteConfirm;
	
	public CreateLeaveType2(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		this.js=(JavascriptExecutor) driver;
		PageFactory.initElements(driver,this);
	}
	public void CreateLeaveMethod() throws IOException
	{
//		wait.until(ExpectedConditions.visibilityOf(EnterNameInput));
//		Thread.sleep(4000);
		waitElementVisibility(driver, EnterNameInput);
		EnterNameInput.sendKeys(ExcelLibrary.getStringValueFromCell("leave", 0, 0));
//		wait.until(ExpectedConditions.visibilityOf(SaveButton));
//		Thread.sleep(4000);
		waitElementVisibility(driver, SaveButton);
//		js=(JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", SaveButton);
		//SaveButton.click();
		javascriptClick(driver, SaveButton);
	}
	
	public void LeaveListMethod() throws InterruptedException
	{
	Thread.sleep(3000);
//	
//	Assert.assertTrue(LeaveList.stream().anyMatch(allLeave->allLeave.getText().contains("personal leaee")),"Leave name is not added"+"personal leavee");
//	Reporter.log("Leave name is added",true);
		for(WebElement allLeave:LeaveList)
		{
			if(allLeave.getText().contains("personal leavee"))
			{
				System.out.println("Leave name is added");
				break;
			}
		}
	}
	
	public void LeaveListRevaliadteMethod() throws InterruptedException
	{
	Thread.sleep(3000);
		for(WebElement allLeave:LeaveList)
		{
			if(allLeave.getText().contains("personal leave"))
			{
				System.out.println("Leave name is edited");
				break;
			}
		}
	}
	
	public void LeaveNameDelete()
	{
//		wait.until(ExpectedConditions.visibilityOf(LeaveNameOption));
//		js.executeScript("arguments[0].click()", LeaveNameOption);
//		
//		wait.until(ExpectedConditions.visibilityOf(LeaveNameDeleteButton));
//		js.executeScript("arguments[0].click()", LeaveNameDeleteButton);
//		
//		wait.until(ExpectedConditions.visibilityOf(LeaveNameDeleteConfirm));
//		js.executeScript("arguments[0].click()", LeaveNameDeleteConfirm);
		
		waitElementVisibility(driver, LeaveNameOption);
		javascriptClick(driver, LeaveNameOption);
		waitElementVisibility(driver, LeaveNameDeleteButton);
		javascriptClick(driver, LeaveNameDeleteButton);
		waitElementVisibility(driver, LeaveNameDeleteConfirm);
		javascriptClick(driver, LeaveNameDeleteConfirm);
	}
	public void LeaveNameClick()
	{
//		wait.until(ExpectedConditions.visibilityOf(WorkName));
//		WorkName.click();
//		wait.until(ExpectedConditions.elementToBeClickable(LeaveName));
//		js.executeScript("arguments[0].click()", LeaveName);
		waitElementClickable(driver, LeaveName);
		javascriptClick(driver, LeaveName);
	}
	
	public void LeaveNameDeleteCheck() throws InterruptedException
	{
		Thread.sleep(5000);
		List<String> leavelist=new ArrayList<String>();
		for(WebElement allLeaveNames:LeaveList)
		{
			leavelist.add(allLeaveNames.getText());
		}
		
		if(!(leavelist.contains("personal leave")))
			System.out.println("Leavename has been deleted");
		else
			System.out.println("Leavename has not been deleted");
	}
}
