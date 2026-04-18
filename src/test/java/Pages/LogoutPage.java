package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage extends BasePage {

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    private By userAccountButton = By.id("header-member-menu-avatar");
    private By accountMenu = By.id("account-menu-popover-content");
    private By logoutButton = By.cssSelector("button[data-testid='account-menu-logout']");
    private By manageAccountButton = By.id("manage-account-link");
    private By logoutText = By.id("ProductHeading");
    private By logoutButtonForm = By.id("logout-submit");


    public void pressProfileIcon(){
        waitForClickable(userAccountButton).click();
    }

    public boolean accountMenuDisplayed(){
       return waitForClickable(accountMenu).isDisplayed();
    }

    public void pressLogoutButton(){
        scrollToElement(logoutButton);
        waitForClickable(logoutButton).click();
    }

    public void waitForLogoutPage(){
        wait.until(driver -> driver.getCurrentUrl().contains("/logout"));
    }

    public boolean logoutFormDisplayed(){
        return waitForVisibility(logoutText).isDisplayed();
    }

    public void pressLogoutButtonForm(){
        waitForClickable(logoutButtonForm).click();
    }

    public void waitForRedirectAfterLogout(){
        wait.until(driver -> !driver.getCurrentUrl().contains("https://trello.com/"));
    }

    public void refreshWindow(){
        driver.navigate().refresh();
    }

    public void navigateBack(){
        driver.navigate().back();
    }

    public void waitForBoardsPage() {
        wait.until(driver -> driver.getCurrentUrl().contains("/boards"));
    }


}
