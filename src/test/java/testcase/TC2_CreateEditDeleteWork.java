package testcase;

import java.io.IOException;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//import pages.CreateWorkType2;
//import pages.EditWorkType;
//import pages.HomePage2;
//import pages.ListManagementPage2;
//import pages.Login;
import basetest.BaseTest;

public class TC2_CreateEditDeleteWork extends BaseTest{
//	 public WebDriver driver=new ChromeDriver();
//	 public ListManagementPage2 listmanagement2=new ListManagementPage2(driver);
//	public CreateWorkType2 createwortype2=new CreateWorkType2(driver);
//	public EditWorkType editworktype=new EditWorkType(driver);
//	public HomePage2 homepage2=new HomePage2(driver);
//	
//	@Test(priority = 1)
//	public void login() throws InterruptedException {
//	driver.manage().window().maximize();
//	driver.get("https://online.actitime.com/it22/login.do");
//	
//	Login loginpage=new Login(driver);
//	loginpage.redirectToApp();
//	loginpage.loginToApp();
//	}
	
	@Test
	public void CreateWork() throws InterruptedException, IOException {
	
	homepage2.ListElementClick();
	
	
	
	listmanagement2.redirectToListManagement();
	
	listmanagement2.TypesOfWorkClick();
	
	
	createwortype2.CreateWorkMethod();
	createwortype2.WorkListValidate();
	}
	
	@Test(dependsOnMethods = "CreateWork")
	public void EditWork() throws InterruptedException, IOException {
	createwortype2.WorkNameClick();
	
	
	editworktype.EditWorkTypeMethod();
	
	createwortype2.WorkListRevalidate();
	}
	
	
	@Test(dependsOnMethods = "EditWork")
	public void DeleteWork() throws InterruptedException {
	
	createwortype2.WorkNameDelete();
	createwortype2.WorkNameDeleteCheck();
	
	listmanagement2.CloseManagementMethod();
	}
	
	@Test(dependsOnMethods = "DeleteWork")
	public void LogOut() {
	homepage2.logoutFromApp();
	
	}

}
