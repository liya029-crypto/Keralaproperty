package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basepkg.BaseClass;

public class HomePage  {
		
		WebDriver driver;
		WebDriverWait wait;
		
		public HomePage(WebDriver driver) {
	        this.driver = driver;   
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        
	        PageFactory.initElements(driver, this);
	    }
		@FindBy(xpath = "//h2[normalize-space()='My Properties']")
		WebElement myproperties;
		@FindBy(xpath="(//*[contains(@class,'d-block p-3 rounded ps-4')])[3]")
		WebElement apclick;
		public String titleVerify() {
			
			wait.until(ExpectedConditions.titleContains("Real Estate Properties in Kerala - Buy, Sell, Rent | Kerala Property"));
			
			return driver.getTitle();
				
		}
		
		public boolean textVerify() {
			wait.until(ExpectedConditions.visibilityOf(myproperties));
			
			return myproperties.isDisplayed();
		}
		public void propertyClick() {
			wait.until(ExpectedConditions.visibilityOf(apclick));
			apclick.click();
			
		}
	}



