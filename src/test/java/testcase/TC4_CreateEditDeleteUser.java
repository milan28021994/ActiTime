package testcase;

import java.io.IOException;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import basetest.BaseTest;

//import pages.AddUser2;
//import pages.HomePage2;
//import pages.Login;
//import pages.User2;


public class TC4_CreateEditDeleteUser extends BaseTest{
//	public WebDriver driver=new ChromeDriver();
//	public HomePage2 homepage2=new HomePage2(driver);
//	public User2 user2=new User2(driver);
//	public AddUser2 adduser2=new AddUser2(driver);
//	
//	@Test
//	public void login() throws InterruptedException  {
//	
//	driver.manage().window().maximize();
//	driver.get("https://online.actitime.com/it22/login.do");
//	
//	Login loginpage=new Login(driver);
//	loginpage.loginToApp();
//	}
//	
	@Test
	public void CreateUser() throws InterruptedException, IOException {
	homepage2.UserClickMethod();
	
	
	
	user2.redirectToUser();
	user2.NewUserClickMethod();
	
	
	adduser2.AddUserMethod();
	
	user2.UserListMethod();
	}
	
	@Test(dependsOnMethods = "CreateUser")
	public void EditUser() throws InterruptedException, IOException {
	user2.UserNameEditMethod();
	
	user2.UserListRevalidateMethod();
	}
	
	@Test(dependsOnMethods = "EditUser")
	public void DeleteUser() throws InterruptedException {
	user2.UserDeleteMethod();
	
	user2.UserNameDeleteCheck();
	}
	
	@Test(dependsOnMethods = "DeleteUser")
	public void LogOut() {
    homepage2.logoutFromApp();
	
}
}
