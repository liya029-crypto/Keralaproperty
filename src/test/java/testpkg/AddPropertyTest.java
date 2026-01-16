package testpkg;

import java.awt.AWTException;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class AddPropertyTest extends BaseClass {
	@Test(priority=1)
	public void propertyName() {
		ap.setValues("land", "home", "cottage","twothousand",4,8,"edfr","hghgyg");
	}
	@Test(priority=2)
	public void categoryClick() {
		ap.addPropertyCategoryclk();
	}
	@Test(priority=3)
	public void selectDrp() {
		ap.selectCategory("House");
		
		
	}
	@Test(priority=9)
	public void countCat() {
		ap.categoryCount();
		
	}
	@Test(priority=10)
	public void allDropdown() {
		ap.printDropdownValues();
	}
	@Test(priority=4)
	public void districtclick() {
		ap.districtClk();
	}
	@Test(priority=5)
	public void districtdrpdn() {
		ap.selectDistrict("Kannur");
	}
	@Test(priority=6)
	public void locationClick() {
		ap.locationclk();
		ap.selectLocationByText();
	}
	
	
	@Test(priority=7)
public void frameMsg() {
		ap.enterDescription("dffgg");
	}
	@Test(priority=8)
	public void fileUploading() throws AWTException {
		ap.clickUploadButton();
		ap.uploadDocument("\"G:\\Documents\\intro.docx\"");
		
	}
	
		
	
	
}
