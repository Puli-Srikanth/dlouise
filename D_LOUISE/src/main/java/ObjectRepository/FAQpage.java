package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FAQpage {

	WebDriver driver;
	public FAQpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h5[@title='Contact us']")
	private WebElement contactus;
	
	@FindBy(xpath = "//h5[@title='Where is My Order?']")
	private WebElement track;

	public WebElement getContactus() {
		return contactus;
	}

	public WebElement getTrack() {
		return track;
	}
	
}
