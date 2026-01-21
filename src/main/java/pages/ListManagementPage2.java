package pages;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;


public class ListManagementPage2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
//	public WebDriver driver;
//	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	
	@FindBy(xpath="//div[text()='List Management']")
	private WebElement ListManagementTitle;

	@FindBy(xpath="//span[text()='Types of Work']")
	private WebElement TypeOfWorkClick;
	
	@FindBy(xpath="//button[@class='components-Buttons-button--IKM9MApF components-Buttons-default--g7RfRZ_H components-ItemListPage-newOptionBtn--Jy1UjtMw components-Buttons-container--s28hMSMm']")
	private WebElement NewTypeButton;
	
	@FindBy(xpath="//span[text()='Leave Types']")
	private WebElement LeaveTypesClick;
	
	@FindBy(xpath="//button[@class='components-Buttons-button--IKM9MApF components-Buttons-default--g7RfRZ_H components-ItemListPage-newOptionBtn--Jy1UjtMw components-Buttons-container--s28hMSMm']")
	private WebElement NewLeaveButton;
	
	@FindBy(xpath="//span[text()='Priority']")
	private WebElement PriorityClick;
	
	@FindBy(xpath="//div[text()='Priority Level']")
	private WebElement PriorityLevelButton;
	
	@FindBy(xpath="//span[text()='high']/../../..")
	private WebElement PriorityNameClick;
	
	@FindBy(xpath="//*[name()='svg' and @class='components-Modal-closeIcon--KQNmTbOj']")
	private WebElement CloseListManagementButton;
	
	public ListManagementPage2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void TypesOfWorkClick()
	{
		/*
		 * wait.until(ExpectedConditions.visibilityOf(TypeOfWorkClick)); //
		 * Thread.sleep(4000); // js =(JavascriptExecutor) driver;
		 * js.executeScript("arguments[0].click()",TypeOfWorkClick); //
		 * TypeOfWorkClick.click();
		 * wait.until(ExpectedConditions.visibilityOf(NewTypeButton)); //
		 * Thread.sleep(4000); NewTypeButton.click();
		 */
		
		waitElementVisibility(driver, TypeOfWorkClick);
		javascriptClick(driver, TypeOfWorkClick);
		waitElementVisibility(driver, NewTypeButton);
		javascriptClick(driver, NewTypeButton);
		
	}
	public void LeavetypesClick()
	{
	//	wait.until(ExpectedConditions.visibilityOf(LeaveTypesClick));
	//	Thread.sleep(4000);
	//	js=(JavascriptExecutor) driver;
		waitElementVisibility(driver, LeaveTypesClick);
		javascriptClick(driver, LeaveTypesClick);
	//	js.executeScript("arguments[0].click()",LeaveTypesClick);
	//	wait.until(ExpectedConditions.visibilityOf(NewLeaveButton));
	//	Thread.sleep(4000);
		waitElementVisibility(driver, NewLeaveButton);
		javascriptClick(driver, NewLeaveButton);
//		NewLeaveButton.click();
		
	}
	
	public void PriorityClickMethod()
	{
		wait.until(ExpectedConditions.visibilityOf(PriorityClick));
		js.executeScript("arguments[0].click()",PriorityClick);
		wait.until(ExpectedConditions.visibilityOf(PriorityLevelButton));
		PriorityLevelButton.click();
		
	}
	
	
	public void CloseManagementMethod() throws InterruptedException
	{
	Thread.sleep(3000);
		CloseListManagementButton.click();
//		javascriptClick(driver, CloseListManagementButton);
		
	}
	
	public void redirectToListManagement()
	{
//		wait.until(ExpectedConditions.visibilityOf(ListManagementTitle));
//		Assert.assertEquals(ListManagementTitle.getText(), "List Management", "user has not navigated to listmanagementPage");
//		Reporter.log("user has navigated to listmanagementPage",true);
//		if(ListManagementTitle.getText().equals("List Management"))
//			System.out.println("user has navigated to listmanagementPage");
//		else
//			System.out.println("user has not navigated to listmanagementPage");
		waitElementVisibility(driver, ListManagementTitle);
		validateTitle(driver, "actiTIME - Enter TT");
	}
}
