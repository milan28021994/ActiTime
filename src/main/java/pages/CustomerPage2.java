package pages;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

public class CustomerPage2 extends BasePage implements AutoConstant{
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;
	
	
@FindBy(xpath = "(//input[@placeholder='Enter Customer Name'])[2]")
private WebElement CustomeranmeTextbox;

@FindBy(xpath="//div[@class='components_button withPlusIcon']")
private WebElement CreateCustomerButton;

public CustomerPage2(WebDriver driver)
{
	this.driver=driver;
	this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	PageFactory.initElements(driver,this);
}

public void CreatCustomerMethod() throws IOException //throws InterruptedException
{
//	wait.until(ExpectedConditions.visibilityOf(CustomeranmeTextbox));
//	Thread.sleep(3000);
	waitElementVisibility(driver, CustomeranmeTextbox);
	CustomeranmeTextbox.sendKeys(ExcelLibrary.getStringValueFromCell("customer", 0, 0));
	CreateCustomerButton.click();
}

}
