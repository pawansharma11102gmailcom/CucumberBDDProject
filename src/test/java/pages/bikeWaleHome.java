package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class bikeWaleHome extends basePageClass
{

	/*define all locators and,
	 *define all methods per page in individual page class
	 * 
	 */
	

	
	public bikeWaleHome(WebDriver driver) {
		super(driver);

		
	}

	@FindBy(xpath="/html/body/div[2]/div/div[2]/div[1]/div[2]/div/div/div/div/div/div[1]/div/input")
	public  WebElement searchbox;
	
	public void searchBike(String bikename)
	{
		searchbox.sendKeys(bikename);
	}
	

	
	@FindBy(xpath="/html/body/div[2]/div/div[2]/div[1]/div[2]/div/div/button")
	public WebElement searchBtn;
	
	public void clickSearchBtn()
	{
		searchBtn.click();
	}
	
}
