package basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import pagepkg.KpLoginPage;
import pagepkg.AddProperty;
import pagepkg.HomePage;


public class BaseClass {
	public static WebDriver driver;
	public static KpLoginPage login;
	public static HomePage hp;
	public static AddProperty ap;
	
	@BeforeSuite
public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://keralaproperty.in/member/login/success");
        driver.manage().window().maximize();
    
	}
	
	@BeforeMethod
	public void bfrmtd() {
	 login=new KpLoginPage(driver);
	 hp = new HomePage(driver);
	 ap=new AddProperty(driver);
	}
	

}

	


