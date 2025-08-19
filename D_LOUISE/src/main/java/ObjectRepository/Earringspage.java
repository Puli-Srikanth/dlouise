package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Earringspage {

	WebDriver driver;
	public Earringspage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//p[text()='Dome Huggies']")
	private WebElement huggies;
	
	public WebElement getHuggies() {
		return huggies;
	}

}
