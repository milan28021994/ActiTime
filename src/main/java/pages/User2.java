package pages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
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



public class User2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
@FindBy(xpath="//span[text()='List of Users']")
private WebElement UserNameTitle;

@FindBy(xpath="//span[text()='Mohanty, Rakesh']/../..")
private WebElement UserNameClick;

@FindBy(xpath="//div[@class='userListPage']//div[@class='userNameContainer clickable']")
private List<WebElement> UserNameList;

@FindBy(xpath="//span[text()='mohanty, rakesh']/../..")
private WebElement UserNameDeleteClick;

@FindBy(xpath="//div[text()='DELETE']/..")
private WebElement DeleteUserButton;

@FindBy(xpath="(//input[@placeholder='First Name'])[2]")
private WebElement UserNameFirstName;

@FindBy(xpath="(//input[@placeholder='Last Name'])[2]")
private WebElement UserNameLastName;

@FindBy(xpath="(//div[@class='hideButton_panelContainer'])[1]")
private WebElement UserCloseIcon;
	
@FindBy(xpath="//div[text()='New User']")
private WebElement NewUserButton;
@FindBy(xpath="//div[@class='pages-navigation-Popups-ProfilePopup-userProfileButton--A8YEuKGx']")
private WebElement ProfileClick;

@FindBy(xpath="//div[text()='Logout']")
private WebElement LogoutClick;

public User2(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

public void redirectToUser()
{
//	wait.until(ExpectedConditions.visibilityOf(UserNameTitle));
	waitElementVisibility(driver, UserNameTitle);
	if(UserNameTitle.getText().equals("List of Users"))
		System.out.println("user has navigated to UserPage");
	else
		System.out.println("user has not navigated to UserPage");
	
}


public void UserListMethod() throws InterruptedException
{
Thread.sleep(3000);
	for(WebElement allUsers:UserNameList)
	{
		if(allUsers.getText().contains("Rakesh"))
		{
			System.out.println("User name is added");
			break;
		}
	}
}


public void UserListRevalidateMethod() throws InterruptedException
{
Thread.sleep(3000);
	for(WebElement allUsers:UserNameList)
	{
		if(allUsers.getText().contains("rakesh"))
		{
			System.out.println("edit User name is added");
			break;
		}
	}
}

public void UserNameDeleteCheck() throws InterruptedException
{
	Thread.sleep(5000);
	List<String> userlist=new ArrayList<String>();
	for(WebElement allUserNames:UserNameList)
	{
		userlist.add(allUserNames.getText());
	}
	
	if(!(userlist.contains("rakesh")))
		System.out.println("Username has been deleted");
	else
		System.out.println("Username has not been deleted");
}

public void UserNameEditMethod() throws IOException
{
//	wait.until(ExpectedConditions.elementToBeClickable(UserNameClick)).click();
//	wait.until(ExpectedConditions.elementToBeClickable(UserNameFirstName)).click();
	waitElementClickable(driver, UserNameClick);
	UserNameClick.click();
	waitElementClickable(driver, UserNameFirstName);
	UserNameFirstName.click();
//	UserNameFirstName.sendKeys(Keys.CONTROL,"a");
//	UserNameFirstName.sendKeys(Keys.DELETE);
	clearDeleteWithoutAssert(UserNameFirstName, driver);
	UserNameFirstName.sendKeys(ExcelLibrary.getStringValueFromCell("user", 3, 0));
//	wait.until(ExpectedConditions.elementToBeClickable(UserNameLastName)).click();
	waitElementClickable(driver, UserNameLastName);
	UserNameLastName.click();
//	UserNameLastName.sendKeys(Keys.CONTROL,"a");
//	UserNameLastName.sendKeys(Keys.DELETE);
	clearDeleteWithoutAssert(UserNameLastName, driver);
	UserNameLastName.sendKeys(ExcelLibrary.getStringValueFromCell("user", 4, 0));
	UserNameLastName.sendKeys(Keys.ENTER);
	
//	wait.until(ExpectedConditions.elementToBeClickable(UserCloseIcon)).click();
	waitElementClickable(driver, UserCloseIcon);
	UserCloseIcon.click();
	
}

public void UserDeleteMethod()
{
//	wait.until(ExpectedConditions.elementToBeClickable(UserNameDeleteClick));
//	js.executeScript("arguments[0].click()", UserNameDeleteClick);
//	wait.until(ExpectedConditions.elementToBeClickable(DeleteUserButton));
//	js.executeScript("arguments[0].click()", DeleteUserButton);
	waitElementClickable(driver, UserNameDeleteClick);
	javascriptClick(driver, UserNameDeleteClick);
	waitElementClickable(driver, DeleteUserButton);
	javascriptClick(driver, DeleteUserButton);
	
	Alert alert=driver.switchTo().alert();
	alert.accept();
}
public void NewUserClickMethod() throws InterruptedException
{
//	wait.until(ExpectedConditions.visibilityOf(NewUserButton));
//	Thread.sleep(4000);
	waitElementVisibility(driver, NewUserButton);
	NewUserButton.click();
	
}

public void ProfileLink1() throws InterruptedException
{
//	wait.until(ExpectedConditions.visibilityOf(ProfileClick));
//	Thread.sleep(2000);
	waitElementVisibility(driver, ProfileClick);
	ProfileClick.click();
}

public void LogOutLink1() throws InterruptedException
{
//	wait.until(ExpectedConditions.visibilityOf(LogoutClick));
//	Thread.sleep(2000);
	waitElementVisibility(driver, LogoutClick);
	LogoutClick.click();
//	Thread.sleep(3000);
}
}
