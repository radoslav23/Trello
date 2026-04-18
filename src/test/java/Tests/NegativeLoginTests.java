package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NegativeLoginTests extends BaseTest {

    LoginPage page;
    @BeforeMethod
    public void setUpTest() {
        page = new LoginPage(driver);
    }
    @AfterMethod
    public void tearDown() {}

    @Test
    public void shouldShowErrorForInvalidEmail()
    {
        page.acceptCookies();
        page.clickLoginButtonHomepage();
        page.waitForLoginPage();
        Assert.assertTrue(page.atlassianHomepage());
        page.typeInvalidEmail();
        page.pressContinueButton();
        Assert.assertEquals(page.errorWhenTypeInvalidEmail(), "Email address must contain text before and after an '@' symbol");
    }

    @Test
    public void loginNotPossibleIfMissingCredentials()
    {
        page.acceptCookies();
        page.clickLoginButtonHomepage();
        page.waitForLoginPage();
        Assert.assertTrue(page.atlassianHomepage());
        page.typeEmail();
        page.pressContinueButton();
        page.clickLoginButtonForm();
        Assert.assertEquals(page.errorWhenTryLoginWithoutPassword(), "Enter your password");
    }

    @Test
    public void shouldShowErrorForInvalidPassword(){
        page.acceptCookies();
        page.clickLoginButtonHomepage();
        page.waitForLoginPage();
        Assert.assertTrue(page.atlassianHomepage());
        page.typeEmail();
        page.pressContinueButton();
        page.typeInvalidPassword();
        page.clickLoginButtonForm();
        Assert.assertEquals(page.errorWhenTryLoginWithWrongPassword(), "Incorrect email address and / or password. If you recently migrated your Trello account to an Atlassian account, you will need to use your Atlassian account password. Alternatively, you can get help logging in.");
    }

    @Test
    public void newUserRedirectedToCreateAccount(){
        page.acceptCookies();
        page.clickLoginButtonHomepage();
        page.waitForLoginPage();
        Assert.assertTrue(page.atlassianHomepage());
        page.typeNewEmail();
        page.pressContinueButton();
        page.waitForSignupPage();
        Assert.assertTrue(page.signupButtonDisplayed());
    }
}
