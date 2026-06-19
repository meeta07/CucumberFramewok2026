package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	
	public LandingPage landingpage;
	public OfferPage offerPage;
	public WebDriver driver;
	
	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}
	
	public LandingPage getLandingPage() {
		landingpage =new LandingPage(driver);
		return landingpage;
	}
	public OfferPage getOfferPage() {
		offerPage =new OfferPage(driver);
		return offerPage;
	}
	public OfferPage OfferPage()
	{
		offerPage = new OfferPage(driver);
		return offerPage;
	}
	
}
