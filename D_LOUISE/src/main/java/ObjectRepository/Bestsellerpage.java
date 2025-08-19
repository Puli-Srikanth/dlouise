package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.WebDriverUtility;

public class Bestsellerpage {

	WebDriver driver;
	public Bestsellerpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[contains(text(),'Filters')]")
	private WebElement filters;
	
	@FindBy(xpath ="//span[text()='In stock']")
	private WebElement stocklink;
	
	@FindBy(xpath = "//span[.='Bracelets']")
	private WebElement prodtype;
	
	@FindBy(xpath = "//span[.='Cubic Zirconia']")
	private WebElement stone;
	
	@FindBy(xpath = "//span[@class='swatches swatch__button swatch__button--circle swatch-gold']")
	private WebElement gold;
	
	@FindBy(xpath = "//span[.='Bangle']")
	private WebElement bangle;
	
	@FindBy(xpath = "//span[text()='View 2 items']")
	private WebElement items;
	
	@FindBy(xpath = "//p[.='CZ Claw Bangle']")
	private WebElement product;

	public WebElement getFilters() {
		return filters;
	}
	
	public WebElement getStocklink() {
		return stocklink;
	}

	public WebElement getProdtype() {
		return prodtype;
	} 

	public WebElement getStone() {
		return stone;
	}

	public WebElement getGold() {
		return gold;
	}

	public WebElement getBangle() {
		return bangle;
	}

	public WebElement getItems() {
		return items;
	}

	public WebElement getProduct() {
		return product;
	}
	
	//business libraries
		public void filter(WebDriverUtility wutil, WebDriver driver)
		{
			stocklink.click();
			prodtype.click();
			stone.click();
			gold.click();
			bangle.click();
			items.click();
			
		}
	
}
