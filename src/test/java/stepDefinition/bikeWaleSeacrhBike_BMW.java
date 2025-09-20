package stepDefinition;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import baseClass.baseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.bikeWaleHome;

public class bikeWaleSeacrhBike_BMW extends baseClass{
	
	bikeWaleHome bike;
	
	@Given("user launches application bikewale.com")
	public void user_launches_application_bikewale_com() throws IOException {
		
        setup();
		bike= new bikeWaleHome(driver);

	}

	@When("user enter BMW bike in search box and search it")
	public void user_enter_bmw_bike_in_search_box_and_search_it() {
		
		
		bike.searchBike("BMW");
		bike.clickSearchBtn();
		log.info("got the bike name " );

	}

	@Then("all the BMW bike details gets displayed")
	public void all_the_bmw_bike_details_gets_displayed() {
		
		boolean b=driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/section[1]/header/h1")).isDisplayed();
		
	
		
		SoftAssert assertion=new SoftAssert();
		assertion.assertTrue(b);
		System.out.println(" test case passed");
		log.info("logger info that test case passed");

	}




}
