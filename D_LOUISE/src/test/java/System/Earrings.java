package System;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepository.Earringspage;
import ObjectRepository.Homepage;
import ObjectRepository.Necklacepage;

public class Earrings extends BaseClass{

	@Test
	public void end3() throws Throwable {
		
		Homepage hp = new Homepage(driver);
		hp.getAd().click();
		Thread.sleep(3000);
		wutil.toMouseHover(driver,hp.getShopby());
		Thread.sleep(3000);
		hp.getEarrings().click();
		
		Earringspage ep = new Earringspage(driver);
		ep.getHuggies().click();
		
		Necklacepage np = new Necklacepage(driver);
		Thread.sleep(3000);
		np.getCart().click();
		Thread.sleep(2000);
		np.getRemove().click();
		
	}
	
}
