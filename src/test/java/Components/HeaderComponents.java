package Components;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderComponents extends BasePage {

    private By acceptCookies = By.id("onetrust-accept-btn-handler");
    private By loginButtonHomepage = By.cssSelector("a[href*='id.atlassian.com/login']");
    private By createButton = By.cssSelector("[data-testid='header-create-menu-button']");

    public HeaderComponents(WebDriver driver) {
        super(driver);
    }

    public void acceptCookies() {
        waitForClickable(acceptCookies).click();
    }

    public void clickLoginButtonHomepage() {
        waitForClickable(loginButtonHomepage).click();
    }

    public boolean loginOnHomepageDisplayed(){
        return waitForVisibility(loginButtonHomepage).isDisplayed();
    }

    public boolean verifyCreateButtonDisplayed() {
        return waitForVisibility(createButton).isDisplayed();
    }
}

