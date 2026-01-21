package pages;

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




public class TaskPage2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	@FindBy (xpath="//div[@class='addNewButton']")
	private WebElement AddNewButton;
	
	@FindBy (xpath="//div[text()='New Customer']")
	private WebElement NewCustomer;
	
	@FindBy(xpath="//div[@class='itemsContainer']//div[contains(@class,'customerNode')]")
	private List<WebElement> CustomerList;
	
	@FindBy(xpath="//div[@class='itemsContainer']//div[text()='Rakesh']/../..//div[@class=\"editButton\"]")
	private WebElement editCustomerButton;
	
	
	
//	@FindBy(xpath="(//div[@class='nameLabel'])[1]")
//	private WebElement customerNameTextbox;
	
	
	
	public TaskPage2(WebDriver driver)
	{
		this.driver=driver;
		
		PageFactory.initElements(driver,this);
	}
	
	public void AddNewButtonLink()
	{
//		wait.until(ExpectedConditions.visibilityOf(AddNewButton));
		waitElementVisibility(driver, AddNewButton);
		AddNewButton.click();
	}
	public void NewCustomerLink()
	{
//		wait.until(ExpectedConditions.visibilityOf(AddNewButton));
		waitElementVisibility(driver, NewCustomer);
		NewCustomer.click();
	}
	
	public void CustomerListValidate() throws InterruptedException
	{
		Thread.sleep(5000);
//		String allCustomerName = null;
		for(WebElement allNames:CustomerList)
		{
			
			if(allNames.getText().equals("Rakesh"))
			{
		
//				Assert.assertEquals(allNames.getText(), "Rakesh", "New Customer is not added");
//				Reporter.log("New Customer added",true);
				System.out.println(allNames.getText());
				System.out.println("New Customer added");
//				allCustomerName=allNames.getText();
				break;
			}
		}
	}
	public void CustomerListRevalidate() throws InterruptedException
	{
		Thread.sleep(5000);
		for(WebElement allNames:CustomerList)
		{
			if(allNames.getText().equals("Rakeshh"))
			{
				System.out.println(allNames.getText());
				System.out.println("Customer has edited");
				break;
			}
	
			
		}
	}
	public void CustomerDeleteCheck() throws InterruptedException
	{
		Thread.sleep(5000); 
		List<String> customerList=new ArrayList<String>();
		for(WebElement allNames:CustomerList)
		{
			customerList.add(allNames.getText());
		}
		
		if(!(customerList.contains("Rakeshh")))
			System.out.println("Customer has been deleted");
		else
			System.out.println("Customer has not been deleted");
	}
	
	public void EditCustomer()
	{
	//	wait.until(ExpectedConditions.elementToBeClickable(editCustomerButton));
		waitElementClickable(driver, editCustomerButton);
		javascriptClick(driver, editCustomerButton);
	//	editCustomerButton.click();
	}

	
	
	
}
