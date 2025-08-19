package System;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import GenericUtility.WebDriverUtility;
import ObjectRepository.Homepage;
import ObjectRepository.Necklacepage;
import ObjectRepository.NewinPage;
import ObjectRepository.Paymentpage;
import ObjectRepository.Shippingpage;

public class Payment extends BaseClass{

	@Test
	public void end2() throws Throwable {
		
		String email = eutil.getDataFromExcelfile("sheet2", 0, 1).toString();
		String first = eutil.getDataFromExcelfile("sheet2", 1, 1).toString();
		String last = eutil.getDataFromExcelfile("sheet2", 2, 1).toString();
		String address = eutil.getDataFromExcelfile("sheet2", 3, 1).toString();
		String city = eutil.getDataFromExcelfile("sheet2", 4, 1).toString();
		String zip = eutil.getDataFromExcelfile("sheet2", 5, 1).toString();
		String phone = eutil.getDataFromExcelfile("sheet2", 6, 1).toString();
		
		Homepage hp = new Homepage(driver);
		hp.getAd().click();
		hp.getNewlink().click();
		
		NewinPage np = new NewinPage(driver);
		np.getNecklace().click();
		
		Necklacepage neck = new Necklacepage(driver);
		neck.checkout(wutil, driver);
		
		Paymentpage pp = new Paymentpage(driver);
		Thread.sleep(3000);
		pp.getEmail().sendKeys(email);
		pp.getFirstname().sendKeys(first);
		pp.getLastname().sendKeys(last);
		pp.getAddress().sendKeys(address);
		pp.getCity().sendKeys(city);
		pp.getZipcode().sendKeys(zip);
		pp.getPhone().sendKeys(phone);
		wutil.getExplicitWaitclick(driver, pp.getShipping());
		pp.getShipping().click();
		
		Shippingpage sp = new Shippingpage(driver);
		wutil.getExplicitWaitclick(driver, sp.getShip());
		sp.getShip().click();
	
	}
}
