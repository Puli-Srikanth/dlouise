package Smoke;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepository.Collectionpage;
import ObjectRepository.Homepage;

public class CollectionModule extends BaseClass{

	@Test
	public void sm1() {
		
		Homepage hp = new Homepage(driver);
		hp.getAd().click();
		hp.getCollection().click();	
	}
}
