package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.WebDriverUtility;

public class Necklacepage {

//	WebDriver driver;
	public Necklacepage(WebDriver driver) {
//		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
		
	@FindBy(id = "AddToCart--template--19424776257593__main")
	private WebElement cart;
	
	@FindBy(name = "checkout")
	private WebElement checkout;
	
	@FindBy(xpath = "//a[@class='cart__item__remove']")
	private WebElement remove;
	
	public WebElement getCart() {
		return cart;
	}
	
	public WebElement getCheckout() {
		return checkout;
	}
	
	public WebElement getRemove() {
		return remove;
	}

	//business libraries
	public void checkout(WebDriverUtility wutil, WebDriver driver)
	{
		cart.click();
		wutil.getExplicitWait(driver, checkout);
		checkout.click();
	}
}
