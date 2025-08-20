package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import WebPages.HomePage;
import base.BaseTest;

public class HomePageTestCases extends BaseTest{
	
	@Test
	public void verifyHomePageTitle() {
		HomePage homepage = new HomePage(driver);
		
		String actualTitle = homepage.getHomePageTitle();
		String expectedTitle = "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		
		System.out.println("Title is " +actualTitle);
		//Assert.assertTrue(actualTitle.contains("ShoppersStack"), "Title Mismatch !!");
		Assert.assertEquals(actualTitle, expectedTitle, "Page Title does not match!");
		String url = homepage.getCurrentUrl();
		System.out.println("URL is "+url);
		Assert.assertTrue(url.toLowerCase().contains("https://www.flipkart.com/"), "Incorrect URL !!");
		
		
	}
	
	

}
