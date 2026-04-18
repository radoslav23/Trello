package Pages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private By loginButonHomepage = By.xpath("//a[@class='Buttonsstyles__Button-sc-1jwidxo-0 kTwZBr']");
    private By atlassianHomepageHeading = By.id("ProductHeading");
    private By emailField = By.cssSelector("input[data-testid='username']");
    private By continueButton = By.xpath("//span[normalize-space()='Continue']");
    private By passwordField = By.xpath("//input[@id='password']");
    private By loginButtonForm = By.xpath("//span[normalize-space()='Log in']");
    private By noTwoFactorVerify = By.xpath("//span[normalize-space()='Continue without two-step verification']");
    private By invalidEmailMessage = By.xpath("//*[contains(text(), \"Email address must contain text before and after an '@' symbol\")]");
    private By acceptCookies = By.id("onetrust-accept-btn-handler");
    private By noPasswordMessage = By.id("password-error");
    private By createButton = By.cssSelector("[data-testid='header-create-menu-button']");
    private By incorrectCredentials = By.xpath("//div[@class='_11c8fhey _syazi7uo']");
    private By signupButton = By.id("signup-submit");

    public void clickLoginButtonHomepage() {
        waitForClickable(loginButonHomepage).click();
    }

    public boolean atlassianHomepage(){
        return waitForVisibility(atlassianHomepageHeading).isDisplayed();
    }

    public void waitForLoginPage() {
        wait.until(driver -> driver.getCurrentUrl().contains("id.atlassian.com"));
    }

    public void typeEmail() {
        type(emailField, "radoslavthris@gmail.com");
    }

    public void pressContinueButton() {
        waitForClickable(continueButton).click();
    }

    public void typePassword() {
        type(passwordField, "wzA3.x78^+*!CGd");
    }

    public void clickLoginButtonForm() {
        waitForClickable(loginButtonForm).click();
    }

    public void skipTwoFactorVerify() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(noTwoFactorVerify));
        element.click();
    }

    public void waitForBoardsPage() {
        wait.until(driver -> driver.getCurrentUrl().contains("/boards"));
    }

    public boolean verifyCreateButtonDisplayed() {
        return waitForVisibility(createButton).isDisplayed();
    }

    public void typeInvalidEmail() {
        type(emailField, "Paul Moore");
    }

    public String errorWhenTypeInvalidEmail(){
        WebElement element = waitForVisibility(invalidEmailMessage);
        return element.getText();
    }

    public void acceptCookies() {
        waitForClickable(acceptCookies).click();
    }

    public String errorWhenTryLoginWithoutPassword(){
        WebElement element = waitForVisibility(noPasswordMessage);
        return element.getText();
    }

    public void typeInvalidPassword() {
        type(passwordField, "tffa#2%");
    }

    public String errorWhenTryLoginWithWrongPassword(){
        WebElement element = waitForVisibility(incorrectCredentials);
        return element.getText();
    }

    public void typeNewEmail() {
        type(emailField, "iv4543dfbah43@gmail.com");
    }

    public void waitForSignupPage() {
        wait.until(driver -> driver.getCurrentUrl().contains("/signup"));
    }

    public boolean signupButtonDisplayed() {
        return waitForVisibility(signupButton).isDisplayed();
    }
}
