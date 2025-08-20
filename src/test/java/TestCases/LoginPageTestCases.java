package TestCases;

import org.testng.annotations.Test;

import WebPages.LoginPage;
import base.BaseTest;


public class LoginPageTestCases extends BaseTest{
	
	@Test
	public void Verifylogin() throws InterruptedException {
	
	LoginPage loginpage = new LoginPage(driver);
	
	String mobileNumber = "7045713031";
	
	loginpage.login(mobileNumber);
	
	System.out.println("✅ Login flow completed, you should be logged in now.");

	}
	
}