package pagepkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddProperty {
	WebDriver driver;
	JavascriptExecutor js;
	WebDriverWait wait;
	
	
	@FindBy(name="proptype")
	WebElement propertyFor;
	
	@FindBy(name="listtype")
	WebElement listingPlan;
	
	@FindBy(name="proplabel")
	WebElement propertyLabel;
	
	@FindBy(name="propcategory")
	WebElement categoryDropdown;
	
	@FindBy(name="propcost")
	WebElement expPrice;
	
	@FindBy(name="propbeds")
	WebElement beds;
	
	@FindBy(name="district")
	WebElement districtDrpdwn;
	@FindBy(name="propbaths")
	WebElement baths;
	
	@FindBy(xpath="//select[@id='proplocation' and @name='proplocation']")
	WebElement locationdropdwn;
	
	@FindBy(name="propaddress")
	WebElement address;
	@FindBy(name="introlabel")
	WebElement advertisement;
	@FindBy(id = "userfile")
	WebElement fileUploadInput;

	
	@FindBy(xpath="//*[contains(@class,'wysihtml5-sandbox')]")
	WebElement descriptionIframe;
	
	@FindBy(xpath="//*[contains(@class,'form-control textarea wysihtml5-editor')]")
	WebElement descriptionBody;
	
	
	
	
	public AddProperty(WebDriver driver) {
		
		this.driver=driver;
		this.js=(JavascriptExecutor) driver;
		//this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	public void setValues(String propertyname,String propertylabel,String propertylist,String priceamt,int four,int five,String addressname,String advertisementTitle) {
		propertyFor.sendKeys(propertyname);
	
		propertyLabel.sendKeys(propertylabel);
	
		listingPlan.sendKeys(propertylist);
		expPrice.sendKeys(priceamt);
		beds.sendKeys(String.valueOf(four));
		baths.sendKeys(String.valueOf(five));
		address.sendKeys(addressname);
		advertisement.sendKeys(advertisementTitle);
		
		
	}
public void addPropertyCategoryclk() {
		
		categoryDropdown.click();
	}
	
   // Select Category
 public void selectCategory(String text) {
        Select select = new Select(categoryDropdown);
        select.selectByVisibleText(text);
        
    }
 public void categoryCount() {
	 Select select = new Select(categoryDropdown);
	 List<WebElement> options=select.getOptions();
		System.out.println(options.size()); 
		for(WebElement op:options) {
			System.out.println(op.getText());
		}
 }
 public void printDropdownValues() {
	    List<WebElement> dropdowns = driver.findElements(By.tagName("select"));

	    for (WebElement dropdown : dropdowns) {
	        Select s = new Select(dropdown);
	        System.out.println("Dropdown options:");

	        for (WebElement option : s.getOptions()) {
	            System.out.println(option.getText());
	        }
	        System.out.println("-----------------");
	    }
	}
 public void districtClk() {
	 districtDrpdwn.click();
 }

    // Select District
    public void selectDistrict(String text1) {
        Select select = new Select(districtDrpdwn);
        select.selectByVisibleText(text1);
    }
    public void locationclk() {
    	locationdropdwn.click();
    }
     
       public void selectLocationByText() 
        {
    	   wait.until(ExpectedConditions.visibilityOf(locationdropdwn));
            Select select = new Select(locationdropdwn);
         
            select.selectByIndex(3);
        }
    
    	
    
    public void enterDescription(String text) {
        driver.switchTo().frame(descriptionIframe); // switch to iframe
        descriptionBody.sendKeys(text); // type inside the editor
        driver.switchTo().defaultContent(); // switch back to main page
    }

    public void uploadDocument(String filePath) throws AWTException {
        
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        Robot robot = new Robot();
        robot.delay(1500);

        // CTRL + V
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        robot.delay(1000);

        // ENTER
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        robot.delay(1000);
    }
    public void clickUploadButton() {
        js.executeScript("arguments[0].scrollIntoView(true);", fileUploadInput);
        js.executeScript("arguments[0].click();", fileUploadInput);
    }


    }

