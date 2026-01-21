package testcase;

import java.io.IOException;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

import basetest.BaseTest;
//import pages.CustomerDetails;
import pages.CustomerPage2;
//import pages.HomePage2;
//import pages.Login;
//import pages.TaskPage2;


public class TC1_CreateEditDeleteCustomer extends BaseTest{
//	 public WebDriver driver=new ChromeDriver();
//	 public TaskPage2 task=new TaskPage2(driver);
//	 public CustomerDetails customerDetails=new CustomerDetails(driver);
//	 public HomePage2 homepage=new HomePage2(driver);
//	 
//@Test
//public void login()
//{
//	
//	driver.manage().window().maximize();
//	driver.get("https://online.actitime.com/it22/login.do");
//	
//	
//}	



@Test
public void CreateCustomer() throws InterruptedException, IOException
{
	
//	Assert.fail();

	homepage.taskLink();
	
	
	task.AddNewButtonLink();
	task.NewCustomerLink();
	
	CustomerPage2 customer=new CustomerPage2(driver);
	customer.CreatCustomerMethod();
	
	task.CustomerListValidate();
	
}
@Test(dependsOnMethods = "CreateCustomer")
public void EditCustomer() throws InterruptedException, IOException
{
	
	task.EditCustomer();
//	task.CustomerNameTextbox();
	
	
	customerDetails.CustomerNameTextbox();
	task.CustomerListRevalidate();
}	

@Test(dependsOnMethods = "EditCustomer")
public void DeleteCustomer() throws InterruptedException
{
	
	
	customerDetails.CustomerDelete();
	
	task.CustomerDeleteCheck();
}

@Test(dependsOnMethods = "DeleteCustomer")
public void logOut()
{
	homepage.logoutFromApp();
}
}

