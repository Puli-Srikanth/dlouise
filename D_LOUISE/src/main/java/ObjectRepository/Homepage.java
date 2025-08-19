package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

	WebDriver driver;
	public Homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "New In")
	private WebElement newlink;
	
	@FindBy(linkText = "Best Sellers")
	private WebElement bestSeller;
	
	@FindBy(linkText = "Collections")
	private WebElement collection;
	
	@FindBy(xpath = "//span[text()='Shop By']")
	private WebElement shopby;
	
	@FindBy(xpath = "//span[contains(text(),'Tennis Necklaces') and @class='navtext']")
	private WebElement shopbyOpt;
	
	@FindBy(xpath = "//span[contains(text(),'All Earrings') and @class='navtext']")
	private WebElement earrings;
	
	@FindBy(partialLinkText = "Paperclip Necklace")
	private WebElement necklace;
	
	@FindBy(linkText = "Our Story")
	private WebElement story;
	
	@FindBy(linkText = "Contact Us & FAQs")
	private WebElement contact;
	
	@FindBy(xpath = "//button[@aria-label='Close dialog']")
	private WebElement ad;

	public WebElement getNewlink() {
		return newlink;	
	}

	public WebElement getBestSeller() {
		return bestSeller;
	}

	public WebElement getCollection() {
		return collection;
	}

	public WebElement getShopby() {
		return shopby;
	}

	public WebElement getShopbyOpt() {
		return shopbyOpt;
	}
	
	public WebElement getEarrings() {
		return earrings;
	}

	public WebElement getNecklace() {
		return necklace;
	}

	public WebElement getStory() {
		return story;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getAd() {
		return ad;
	}
}
