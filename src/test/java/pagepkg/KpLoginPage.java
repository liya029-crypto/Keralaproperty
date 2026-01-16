package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpLoginPage {
	WebDriver driver;
	@FindBy(name="ulogin")
	WebElement kpemail;
	@FindBy(name="upass")
	WebElement kppwd;
	@FindBy(xpath="//input[@id='sub_logbtn']")
	WebElement kplogin;
	public KpLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setValues(String email,String pswd) {
		kpemail.sendKeys(email);
		kppwd.sendKeys(pswd);
	}
	public void loginClick() {
		kplogin.click();
	}
	
	

}
