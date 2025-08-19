package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewinPage {

	WebDriver driver;
	public NewinPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(partialLinkText = "Molten Medium Hoops")
	private WebElement necklace;
	
	@FindBy(xpath = "//span[text()='Sort by']")
	private WebElement sort;
	
	@FindBy(linkText = "Alphabetically, A-Z")
	private WebElement a_z;
	
	public WebElement getNecklace() {
		return necklace;
	}

	public WebElement getSort() {
		return sort;
	}

	public WebElement getA_z() {
		return a_z;
	}

}
