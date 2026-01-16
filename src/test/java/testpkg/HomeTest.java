package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;

public class HomeTest extends BaseClass {
	@Test(priority=1)
	public void test() {
		String actualtitle=hp.titleVerify();
		//System.out.println(actualtitle);
		Assert.assertEquals(actualtitle, "Real Estate Properties in Kerala - Buy, Sell, Rent | Kerala Property");
	
	}
	@Test(priority=2)
	public void textverify() {
		boolean actualtext=hp.textVerify();
		Assert.assertTrue(actualtext, "not displayed");
	}
	@Test(priority=3)
public void clicking() {
	hp.propertyClick();
}
	

}
