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

public class CreateWorkType2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
		@FindBy(xpath="//input[@id=\"title\"]")
		private WebElement WorknameTextBox;

		@FindBy(xpath="//button[@type='submit']")
		private WebElement SaveButton;
		
		@FindBy(xpath="//span[@class='containers-TypesOfWorkItemList-itemName--SmemZkFP components-TruncatedText-oneLine--k4DPsC7f']")
		private  List<WebElement> WorkList;
		
		@FindBy(xpath="//span[text()='home-taskk']/../../../..")
		private WebElement WorkName;
		
		@FindBy(xpath="//span[text()='home-task']/../../../../../..//div[@class='components-ItemListPage-ItemActions-trigger--P344Z4vy']")
		private WebElement WorkNameOption;
		
		@FindBy(xpath="(//div[@class='components-ItemListPage-ItemActions-ItemActionTrigger-trigger--EUSDGTKQ components-ItemListPage-ItemActions-ItemActionTrigger-withLabel--ilmcnHVS'])[2]")
		private WebElement WorkNameDeleteButton;
		
		@FindBy(xpath="//button[text()='OK, Delete']")
		private WebElement workNameDeleteConfirm;
		
		public CreateWorkType2(WebDriver driver)
		{
			this.driver=driver;
			this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
			this.js = (JavascriptExecutor) driver;
			PageFactory.initElements(driver,this);
		}
		
		public void CreateWorkMethod() throws IOException
		{
			//WorknameTextBox.sendKeys("home-taskk ");
			WorknameTextBox.sendKeys(ExcelLibrary.getStringValueFromCell("work", 0, 0));
			javascriptClick(driver, SaveButton);
			//js.executeScript("arguments[0].click()", SaveButton);
			//SaveButton.click();
		}
		
		public void WorkNameClick()
		{
	//		wait.until(ExpectedConditions.visibilityOf(WorkName));
	//		WorkName.click();
//			wait.until(ExpectedConditions.elementToBeClickable(WorkName));
//			js.executeScript("arguments[0].click()", WorkName);
			waitElementClickable(driver, WorkName);
			javascriptClick(driver, WorkName);
		}
		
		
		public void WorkListValidate() throws InterruptedException
		{
			Thread.sleep(5000);
			for(WebElement allWorkNames:WorkList)
			{
				if(allWorkNames.getText().equals("home-taskk"))
				{
					System.out.println(allWorkNames.getText());
					System.out.println("WorkName added");
					break;
				}
		
				
			}
			
		}
		
		public void WorkListRevalidate() throws InterruptedException
		{
			Thread.sleep(5000);
			for(WebElement allWorkNames:WorkList)
			{
				if(allWorkNames.getText().equals("home-task"))
				{
					System.out.println(allWorkNames.getText());
					System.out.println("WorkName edited successfully");
					break;
				}
		
				
			}
			
		}
		
		public void WorkNameDelete() throws InterruptedException
		{
//			wait.until(ExpectedConditions.elementToBeClickable(WorkNameOption));
//			js.executeScript("arguments[0].click()", WorkNameOption);
//			Thread.sleep(5000);
//			wait.until(ExpectedConditions.elementToBeClickable(WorkNameDeleteButton));
//			js.executeScript("arguments[0].click()", WorkNameDeleteButton);
//			
//			wait.until(ExpectedConditions.elementToBeClickable(workNameDeleteConfirm));
//			js.executeScript("arguments[0].click()", workNameDeleteConfirm);
			waitElementClickable(driver, WorkNameOption);
			javascriptClick(driver, WorkNameOption);
			
			waitElementClickable(driver, WorkNameDeleteButton);
			javascriptClick(driver, WorkNameDeleteButton);
			
			waitElementClickable(driver, workNameDeleteConfirm);
			javascriptClick(driver, workNameDeleteConfirm);
		}
		
		public void WorkNameDeleteCheck() throws InterruptedException
		{
			Thread.sleep(5000);
			List<String> worklist=new ArrayList<String>();
			for(WebElement allWorkNames:WorkList)
			{
				worklist.add(allWorkNames.getText());
			}
			
			if(!(worklist.contains("home-task")))
				System.out.println("Workname has been deleted");
			else
				System.out.println("Workname has not been deleted");
		}
		
		
		
		
}
