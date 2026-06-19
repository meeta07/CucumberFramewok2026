package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.*;

import io.cucumber.java.en.*;
import pageObjects.LandingPage;
import pageObjects.OfferPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OfferPageStepDefinition {
	public WebDriver driver;
	public String landingPageProductName;
	public String offerPageProductName;
	PageObjectManager pageObjectManager;
	TestContextSetup testContextSetup;
	
	 public OfferPageStepDefinition(TestContextSetup testcontextsetup) {
		 this.testContextSetup=testcontextsetup;
	 }
	public void switchToOffersPage() throws InterruptedException {

		LandingPage landingpage=testContextSetup.pageObjectManager.getLandingPage();
		landingpage.selectTopDeals(); //next page opens in new tab
	    Thread.sleep(2000);
	    testContextSetup.genericUtils.switchWindowToChild();

	}
	@Then("^User searched for (.+) shortname in offers page to check if product exist with same name$")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {  
		switchToOffersPage();
		OfferPage offerPage=testContextSetup.pageObjectManager.OfferPage();
	    offerPage.searchItem(shortName);
	    offerPageProductName=offerPage.getProductName();             //<tr><td>Tomato</td>   
	}

	@Then("Validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
		Assert.assertEquals(testContextSetup.landingPageProductName, offerPageProductName);
	}
}
