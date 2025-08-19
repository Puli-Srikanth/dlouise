package System;

import org.testng.annotations.Test;
import GenericUtility.BaseClass;
import ObjectRepository.Contactpage;
import ObjectRepository.FAQpage;
import ObjectRepository.Homepage;

public class ContactUs extends BaseClass{

	@Test
		public void end1() throws Throwable {
		
		Homepage hp = new Homepage(driver);
		Thread.sleep(3000);
		hp.getAd().click();
		
		wutil.toHandleJSinScrollBy(driver, 0, 2000);
		wutil.toHandleJSinScrollTo(driver, 2000, 9000);
		
		Thread.sleep(3000);
		hp.getContact().click();
		
		FAQpage faq = new FAQpage(driver);
		faq.getContactus().click();
		
		Contactpage cp = new Contactpage(driver);
		Thread.sleep(3000);
		cp.getWhatsapp().click();
	}
}