	package TestCases;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	
	import io.github.bonigarcia.wdm.WebDriverManager;
	
	public class ParallelExecutionTestCase {
	
		WebDriver driver;
		@Test
		public void verifyTitle() throws InterruptedException {
	
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.saucedemo.com/v1/");
			Assert.assertEquals(driver.getTitle(), "Swag Labs");
			Thread.sleep(2000);
			driver.quit();
		}
		@Test
		public void verifyLogo() throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.saucedemo.com/v1/");
			WebElement logo = 	driver.findElement(By.xpath("//div[@class=\"login_logo\"]"));
			Assert.assertTrue(logo.isDisplayed());
			Thread.sleep(2000);
			driver.quit();
	
	
		}
	
	
	
	}
