package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Paymentpage {

	WebDriver driver;
	public Paymentpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(name = "firstName")
	private WebElement firstname;
	
	@FindBy(name = "lastName")
	private WebElement lastname;
	
	@FindBy(id = "shipping-address1")
	private WebElement address;
	
	@FindBy(name = "city")
	private WebElement city;
	
	@FindBy(xpath = "//input[@placeholder='ZIP code']")
	private WebElement zipcode;
	
	@FindBy(xpath = "//input[@placeholder='Phone']")
	private WebElement phone;
	
	@FindBy(xpath = "//span[text()='Continue to shipping']/ancestor::button[@type='submit']")
	private WebElement shipping;

	public WebElement getEmail() {
		return email;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getAddress() {
		return address;
	}
	
	public WebElement getCity() {
		return city;
	}

	public WebElement getZipcode() {
		return zipcode;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getShipping() {
		return shipping;
	}
	
}
