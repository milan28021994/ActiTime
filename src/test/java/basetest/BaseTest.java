package basetest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import autoconstant.AutoConstant;
import pages.AddUser2;
import pages.CreateLeaveType2;
import pages.CreateWorkType2;
import pages.CustomerDetails;
import pages.EditLeaveType;
import pages.EditWorkType;
import pages.HomePage2;
import pages.ListManagementPage2;
import pages.Login;
import pages.TaskPage2;
import pages.User2;

public class BaseTest implements AutoConstant {
public static WebDriver driver;
public HomePage2 homepage;
public CustomerDetails customerDetails;
public TaskPage2 task;
public ListManagementPage2 listmanagement2;
public HomePage2 homepage2;
public EditWorkType editworktype;
public CreateWorkType2 createwortype2;
public CreateLeaveType2 createleavetype2;
public EditLeaveType editleavetype;
public User2 user2;
public AddUser2 adduser2;
	
	@BeforeClass
	@Parameters("browser")
	public void setup(@Optional("chrome")String browser) throws IOException
	{
		if(browser.equalsIgnoreCase("chrome"))
			driver=new ChromeDriver();
		else if(browser.equalsIgnoreCase("edge"))
			driver=new EdgeDriver();
		else if(browser.equalsIgnoreCase("firefox"))
			driver=new FirefoxDriver();
		driver.manage().window().maximize();
		FileInputStream fis=new FileInputStream(properties_path);
		Properties properties=new Properties();
		properties.load(fis);
		driver.get(properties.getProperty("url"));

	//	driver.manage().window().maximize();
	//	driver.get("https://online.actitime.com/it22/login.do");
		Login login=new Login(driver);
		login.redirectToApp();
		login.loginToApp();
	}
	
	@BeforeMethod
	public void objectInitialization()
	{
		homepage = new HomePage2(driver);
		task = new TaskPage2(driver);
		customerDetails = new CustomerDetails(driver);
		task = new TaskPage2(driver);
		listmanagement2 = new ListManagementPage2(driver);
		homepage2 =new HomePage2(driver);
		editworktype = new EditWorkType(driver);
		createwortype2 = new CreateWorkType2(driver);
		createleavetype2 = new CreateLeaveType2(driver);
		editleavetype = new EditLeaveType(driver);
		user2=new User2(driver);
		adduser2=new AddUser2(driver);
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
