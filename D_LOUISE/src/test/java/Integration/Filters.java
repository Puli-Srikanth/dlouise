package Integration;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepository.Bestsellerpage;
import ObjectRepository.Homepage;
import ObjectRepository.NewinPage;

public class Filters extends BaseClass{

	@Test
	public void int1() throws InterruptedException {
		
		Homepage hp = new Homepage(driver);
		hp.getAd().click();
		hp.getBestSeller().click();
		
		Bestsellerpage bs = new Bestsellerpage(driver);
		bs.getFilters().click();
		wutil.getExplicitWait(driver, bs.getStocklink());
		bs.getStocklink().click();
		bs.getProdtype().click();
		bs.getStone().click();
		bs.getGold().click();
		bs.getBangle().click();
		wutil.getExplicitWait(driver, bs.getItems());
		bs.getItems().click();
 
	}
}
