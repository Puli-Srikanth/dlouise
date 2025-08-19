package Smoke;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepository.Homepage;

public class ShopbyModule extends BaseClass{

		@Test
		public void sm2() throws Throwable {
			
			Homepage hp = new Homepage(driver);
			hp.getAd().click();
			Thread.sleep(3000);
			wutil.toMouseHover(driver,hp.getShopby());
			Thread.sleep(3000);
			hp.getShopbyOpt().click();	
		}
}
