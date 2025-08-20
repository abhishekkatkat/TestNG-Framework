package WebPages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductSearch {
	
	WebDriver driver;
	
	private By searchBar  = By.xpath("//input[@name=\"q\"]");
	private By searchIcon = By.xpath("//button[@class=\"_2iLD__\"]");
	private By selectProduct = By.xpath("(//img[contains(@src,'imahd8725zchkgmn.jpeg')])[1]");
	private By buyNowButton = By.xpath("//button[@class=\"QqFHMw vslbG+ _3Yl67G _7Pd1Fp\"]");
	
	public ProductSearch(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterProductName(String productName) throws InterruptedException {
		Thread.sleep(5000);
		driver.findElement(searchBar).sendKeys(productName);
		
	}
	
	public void clickSearchIcon() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(searchIcon).click();
		
	}
	
	public void clickProduct() throws InterruptedException {
		driver.findElement(selectProduct).click();
		
		Thread.sleep(5000);
		String currentWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();
		for(String window : allWindows) {
			if(!window.equals(currentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}
	
	public void clickBuyNowButton() throws InterruptedException {
    	Thread.sleep(5000);
    	driver.findElement(buyNowButton).click();
    	
	}
	
	public void search(String productName) throws InterruptedException {
		Thread.sleep(5000);
		enterProductName(productName);
		Thread.sleep(1000);
		clickSearchIcon();
		 Thread.sleep(3000);
		 clickProduct();
		 Thread.sleep(5000);
		 
		clickBuyNowButton();
		
		
	}
	
}

