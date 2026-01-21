package pages;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;

public class HomePage2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy(xpath="//span[text()='Tasks']")
	private WebElement TasksClick;

	@FindBy(xpath="//div[@class='pages-navigation-Popups-ProfilePopup-userProfileButton--A8YEuKGx']")
	private WebElement ProfileClick;

	@FindBy(xpath="//div[text()='Logout']")
	private WebElement LogoutClick;
	
	@FindBy(xpath="//span[text()='List Management']")
	private WebElement ListManagemnetClick;
	
	@FindBy(xpath="//span[text()='Users']")
	private WebElement UserClick;
	
	public HomePage2(WebDriver driver)
	{
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	
	public void taskLink()
	{
	//	wait.until(ExpectedConditions.visibilityOf(TasksClick));
		waitElementVisibility(driver, TasksClick);
		TasksClick.click();
	}
	
	public void logoutFromApp()
	{
//		wait.until(ExpectedConditions.visibilityOf(ProfileClick));
//		js.executeScript("arguments[0].click()", ProfileClick);
		//ProfileClick.click();
		waitElementVisibility(driver, ProfileClick);
		javascriptClick(driver, ProfileClick);
//		wait.until(ExpectedConditions.visibilityOf(LogoutClick));
//		js.executeScript("arguments[0].click()", LogoutClick);

		//LogoutClick.click();
		waitElementVisibility(driver, LogoutClick);
		javascriptClick(driver, LogoutClick);
		
//		Assert.assertTrue(driver.getTitle().contains("Login"), "user has not logout");
//		Reporter.log("user has logout",true);
		waitTitleContains(driver, "Login");
		
//		if(driver.getTitle().contains("Login"))
//			System.out.println("user has logout");
//		else
//			System.out.println("user has not logout");
	}
	public void ListElementClick()
	 {
//		 wait.until(ExpectedConditions.visibilityOf(ListManagemnetClick));
		waitElementVisibility(driver, ListManagemnetClick);
		javascriptClick(driver, ListManagemnetClick);
//		 Thread.sleep(4000);
//		 js=(JavascriptExecutor) driver;
//		 js.executeScript("arguments[0].click()", ListManagemnetClick);
//		 ListManagemnetClick.click();
	 }
	
	public void UserClickMethod() throws InterruptedException
	{
//	 wait.until(ExpectedConditions.visibilityOf(UserClick));
//	//	Thread.sleep(4000);
//		UserClick.click();
		waitElementVisibility(driver, UserClick);
		UserClick.click();
	}

}
