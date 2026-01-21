package testcase;

import java.io.IOException;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//import pages.CreateLeaveType2;
//import pages.EditLeaveType;
//import pages.HomePage2;
//import pages.ListManagementPage2;
//import pages.Login;
import basetest.BaseTest;

public class TC3_CreateEditDeleteLeave extends BaseTest{
//	public WebDriver driver=new ChromeDriver();
//	public HomePage2 homepage2=new HomePage2(driver);
//	public ListManagementPage2 listmanagement2=new ListManagementPage2(driver);
//	public CreateLeaveType2 createleavetype2=new CreateLeaveType2(driver);
//	public EditLeaveType editleavetype=new EditLeaveType(driver);
//	
//	@Test
//	public void login() throws InterruptedException  {
//	
//	driver.manage().window().maximize();
//	driver.get("https://online.actitime.com/it22/login.do");
//	
//	Login loginpage=new Login(driver);
//	loginpage.redirectToApp();
//	loginpage.loginToApp();
//	}
	
	@Test
	public void CreateLeave() throws InterruptedException, IOException {
	
	homepage2.ListElementClick();
	
	
	listmanagement2.redirectToListManagement();
	listmanagement2.LeavetypesClick();
	
	
	createleavetype2.CreateLeaveMethod();
	
	createleavetype2.LeaveListMethod();
	}

	@Test(dependsOnMethods = "CreateLeave")
	public void EditLeave() throws InterruptedException, IOException {
	createleavetype2.LeaveNameClick();
	
	
	editleavetype.EditLaveTypeMethod();
	
	createleavetype2.LeaveListRevaliadteMethod();
	}
	
	@Test(dependsOnMethods = "EditLeave")
	public void DeleteLeave() throws InterruptedException {
	createleavetype2.LeaveNameDelete();
	createleavetype2.LeaveNameDeleteCheck();
	
	listmanagement2.CloseManagementMethod();
	}
	
	@Test(dependsOnMethods = "DeleteLeave")
	public void LogOut()
	{
	homepage2.logoutFromApp();
	
	
}
}