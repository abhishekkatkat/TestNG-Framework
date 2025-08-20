package TestCases;

import org.testng.annotations.*;
import org.testng.Assert;

import WebPages.AmazonLoginPageForDDT;
import base.BaseTest02;

public class AmazonLoginPageDDTTestCase extends BaseTest02 {

    @DataProvider(name = "credentials")
    public Object[][] credentials() {
        return new Object[][] {
            {"abhishekkatkar10102000@gmail.com", "@Abhi10102000", true},
            {"bharatikatkar1972@gmail.com", "@Bharati0106", true},
            {"validuser@example.com", "wrongPassword", true},
            {"", "noEmail", false},
            {"noPassword@example.com", "", true}
        };
    }

    @Test(dataProvider = "credentials")
    public void testAmazonSignIn(String email, String pwd, boolean expectedSuccess) throws InterruptedException {
        AmazonLoginPageForDDT signIn = new AmazonLoginPageForDDT(driver);

        signIn.enterEmail(email);
        signIn.enterPassword(pwd);
        signIn.clickSignIn();

        // simple check: if still on sign-in page, login failed
        boolean isLoggedIn = !driver.getCurrentUrl().contains("/ap/signin");

        Assert.assertEquals(isLoggedIn, expectedSuccess,
                "Expected login success: " + expectedSuccess);
    }
}
