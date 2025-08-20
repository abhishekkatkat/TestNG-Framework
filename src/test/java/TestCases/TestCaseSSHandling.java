package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;



@Listeners(Utils.HandleListeners.class)   // ✅ full package reference works too
public class TestCaseSSHandling {

    WebDriver driver;

    @BeforeMethod
    public void setUp(ITestContext context) {
        driver = new ChromeDriver();
        context.setAttribute("driver", driver);
    }

    @Test
    public void failedTestCaseHandled() {
        driver.get("https://www.google.com/");
        Assert.assertEquals(driver.getTitle(), "Yahoo"); // force fail → screenshot
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
