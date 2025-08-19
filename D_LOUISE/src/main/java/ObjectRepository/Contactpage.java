package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactpage {

	WebDriver driver;
	public Contactpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h5[@class='css-fhhsyq en9dxw81']")
	private WebElement whatsapp;
	
	public WebElement getWhatsapp() {
		return whatsapp;
	}
}
