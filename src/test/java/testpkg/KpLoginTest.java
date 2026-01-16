package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class KpLoginTest extends BaseClass {
	@Test
	public void logintest() {
		
			
			login.setValues("liya01234@gmail.com", "@liya@123");
			login.loginClick();
		}
		
	}


