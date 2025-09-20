package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class basePageClass 
{

	
	public  WebDriver driver;
	
	
	basePageClass(WebDriver driver)
	{
	
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	
	}
}
