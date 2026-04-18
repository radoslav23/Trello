package Base;

import Components.HeaderComponents;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {
    protected WebDriver driver;
    protected LoginPage page;
    protected HeaderComponents header;

    @BeforeClass
    public void beforeClass() {
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get("https://trello.com/");
        page = new LoginPage(driver);
        header = new HeaderComponents(driver);
    }

    @AfterClass
    public void afterClass() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void login() {
        header.acceptCookies();
        header.clickLoginButtonHomepage();
        page.waitForLoginPage();
        page.typeEmail();
        page.pressContinueButton();
        page.typePassword();
        page.clickLoginButtonForm();
        page.waitForBoardsPage();
    }

}
