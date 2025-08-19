package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Paperclippage {

	WebDriver driver;
	public Paperclippage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@class='shopify-payment-button__button shopify-payment-button__button--unbranded']")
	private WebElement moreoptions;
	
	public WebElement getMoreoptions() {
		return moreoptions;
	}
	
}
