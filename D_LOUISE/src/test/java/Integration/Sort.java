package Integration;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepository.Homepage;
import ObjectRepository.NewinPage;

public class Sort extends BaseClass{

		@Test
		public void int2() throws Throwable {
			
			Homepage hp = new Homepage(driver);
			hp.getAd().click();
			hp.getNewlink().click();
			
			NewinPage np = new NewinPage(driver);
			np.getSort().click();
			Thread.sleep(3000);
			np.getA_z().click();
	
		}
	}
