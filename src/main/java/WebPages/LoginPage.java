package WebPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{
	WebDriver driver;
	
	private By loginButton = By.xpath("	//a[@href='/account/login?ret=/']");
	private By mobileNumberInput = By.xpath("//input[@class=\"r4vIwl BV+Dqf\"]");
	private By requestOtp = By.xpath("//button[@class=\"QqFHMw twnTnD _7Pd1Fp\"]");
	private By verifyOtpButton = By.xpath("//button[@class=\"QqFHMw llMuju M5XAsp\"]");
	

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        
    }
    
    public void clickLogin() {
    	
    	driver.findElement(loginButton).click();
  
    }
    
    public void enterMobileNumber(String mobileNumber) {
    	driver.findElement(mobileNumberInput).sendKeys(mobileNumber);
    	
    }
    
    public void clickRequestOtp() {
    	
    	driver.findElement(requestOtp).click();
    	
    }
    
    public void waitForOtpEntry() throws InterruptedException {
    	Thread.sleep(9000);
    }
    
    public void clickVerifyOtp() {
    	driver.findElement(verifyOtpButton).click();
    }
    
    public void login(String mobileNumber) throws InterruptedException {
    	
    	clickLogin();
    	
    	Thread.sleep(2000);
    	enterMobileNumber(mobileNumber);
    	Thread.sleep(1000);
    	clickRequestOtp();
    	waitForOtpEntry();
    	clickVerifyOtp();
    }
}