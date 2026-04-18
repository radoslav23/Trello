package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    LoginPage page;
    @BeforeMethod
    public void setUpTest() {
        page = new LoginPage(driver);
    }
    @AfterMethod
    public void tearDown() {}

    @Test
    public void loginTest()
    {
        login();
        Assert.assertTrue(page.verifyCreateButtonDisplayed());
    }

}
