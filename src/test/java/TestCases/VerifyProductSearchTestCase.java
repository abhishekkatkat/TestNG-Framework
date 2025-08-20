package TestCases;

import org.testng.annotations.Test;

import WebPages.LoginPage;
import WebPages.ProductSearch;
import base.BaseTest;

public class VerifyProductSearchTestCase extends BaseTest{

	@Test
	public void verifyProductSearch() throws InterruptedException {
		
		
		LoginPage loginPage = new LoginPage(driver);
        String mobileNumber = "9819830503";   // ✅ Use your registered number
        loginPage.login(mobileNumber);   
        
        System.out.println("Successfully Logged in");
		
		ProductSearch productsearch = new ProductSearch(driver);
		String productName = "Mobile";
		productsearch.search(productName);
		
		System.out.println("Product search successfully");
		
		
	}
	
}