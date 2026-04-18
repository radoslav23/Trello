package Tests;

import Base.BaseTest;
import Components.HeaderComponents;
import Pages.LogoutPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    LogoutPage page;
    HeaderComponents header;
    @BeforeMethod
    public void setUpTest()
    {
        page = new LogoutPage(driver);
        header = new HeaderComponents(driver);
    }

    @AfterMethod
    public void tearDownTest()
    {
        page = null;
    }

    @Test
    public void userStayLoggedIfCancelLogout()
    {
        login();
        page.pressProfileIcon();
        Assert.assertTrue(page.accountMenuDisplayed());
        page.pressLogoutButton();
        page.waitForLogoutPage();
        Assert.assertTrue(page.logoutFormDisplayed());
        page.refreshWindow();
        page.navigateBack();
        page.waitForBoardsPage();
        Assert.assertTrue(header.verifyCreateButtonDisplayed());
    }

    @Test
    public void logoutTest()
    {
        login();
        page.pressProfileIcon();
        Assert.assertTrue(page.accountMenuDisplayed());
        page.pressLogoutButton();
        page.waitForLogoutPage();
        Assert.assertTrue(page.logoutFormDisplayed());
        page.pressLogoutButtonForm();
        page.waitForRedirectAfterLogout();
        Assert.assertTrue(header.loginOnHomepageDisplayed());
    }
}
