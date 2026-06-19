package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.*;

import io.cucumber.java.en.*;
import pageObjects.LandingPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class LandingPageStepDefinition {
	public WebDriver driver;
	public String landingPageProductName;
	public String offerpageProductName;
	TestContextSetup testcontextsetup;
	LandingPage landingPage;
	 public LandingPageStepDefinition(TestContextSetup testcontextsetup) {
		 this.testcontextsetup=testcontextsetup;
		 this.landingPage =testcontextsetup.pageObjectManager.getLandingPage();
	 }
	
	@Given("User is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() {
		Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
	}
	@When("^User searched with Shortname (.+) and extrasted actual name of the product$")
	public void user_searched_with_shortname_and_extrasted_actual_name_of_the_product(String shortName) throws InterruptedException {
		landingPage.searchItem(shortName);
	    System.out.println("Here");
	    Thread.sleep(2000);
	    testcontextsetup.landingPageProductName=landingPage.getProductName().split("-")[0].trim();    //<h4 class=\"product-name\">Tomato - 1 Kg</h4>
	    System.out.println(landingPageProductName +" is extracted from Home page");
	}

}
