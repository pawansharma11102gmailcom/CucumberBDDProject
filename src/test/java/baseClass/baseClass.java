package baseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.logging.log4j.core.config.Loggers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class baseClass 
{
	public static WebDriver driver;
	
	static String file="D:/new/CucumberBasicBDD/src/test/java/configuration/config.properties";

	public static Properties property;
	
	public static FileInputStream fis;
	
	public static Logger log= Logger.getLogger(baseClass.class);
	
	
//	public static void main(String[] args) throws IOException {
//		
//		fis= new FileInputStream(file);
//		property=new Properties();
//		property.load(fis);
//		String s=property.getProperty("browser");
//		//System.out.println(s);
//	}
	
	@BeforeSuite
	public static void setup() throws IOException
	{
		fis= new FileInputStream(file);
		property=new Properties();
		property.load(fis);
		log.info("property gets loaded");
		property.getProperty("browser");
		log.info("browser--> "+property.getProperty("browser")+" loaded successfully");
		
		if(property.getProperty("browser").equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(property.getProperty("url"));
			log.info("application gets launched : "+property.getProperty("url") );
		}
	
		
		
		
		
		
	}
	
	@AfterSuite
	public void tearDown()
	{
		if(driver!=null)
		{
			driver.close();
			driver.quit();
		}
	}
	
	
	
	

}
