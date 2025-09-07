package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class westFloridaPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // Locators
    private By cookieDismiss = By.cssSelector("a.cc-btn.cc-dismiss");
    private By searchBox = By.xpath("//*[@id='wrapper']//form//label/input");
    private By searchButton = By.xpath("//*[@id='wrapper']//form//input[@type='submit' or @type='button']");
    private By programsMenu = By.xpath("//*[@id='menu-item-264']/a");
    private By tobaccoSubmenu = By.xpath("//*[@id='menu-item-344']/a");
    private By quitTobaccoArticle = By.xpath("//*[@id='post-340']//div[1]//h2/a");
    private By systemsChangeArticle = By.xpath("//*[@id='post-340']//div[2]//h2/a"); // Changed to click the <a>
    private By trainingArticle = By.xpath("//*[@id='post-340']//div[3]//h2/a");
    private By myAccountMenu = By.xpath("//li[a/span[text()='My Account']]/a");
    private By registerLink = By.xpath("//li[a/span[text()='My Account']]/div/a[contains(text(),'Register')]");

    public westFloridaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public void dismissCookiesIfPresent() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cookieDismiss)).click();
        } catch (TimeoutException ignored) {
        }
    }

    public void typeSearchText(String text) {
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        search.clear();
        search.sendKeys(text);
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void verifySearchResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("main")));
    }

    // Programs menu
    public void hoverProgramsMenu() {
        WebElement programs = wait.until(ExpectedConditions.visibilityOfElementLocated(programsMenu));
        actions.moveToElement(programs).perform();
    }

    public void clickTobaccoSubmenu() {
        wait.until(ExpectedConditions.elementToBeClickable(tobaccoSubmenu)).click();
    }

    public void clickQuitTobaccoArticle() {
        wait.until(ExpectedConditions.elementToBeClickable(quitTobaccoArticle)).click();
    }

    public void goBackToProgramsMenu() {
        // Navigate back and hover again to re-open menu
        driver.navigate().back();
        hoverProgramsMenu();
    }

    public void clickSystemsChangeArticle() {
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(systemsChangeArticle));
        elem.click();
    }

    public void clickTrainingArticle() {
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(trainingArticle));
        elem.click();
    }

    // My Account menu
    public void hoverMyAccountMenu() {
        WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountMenu));
        actions.moveToElement(account).perform();
    }

    public void clickRegister() {
        try {
            // Hover My Account menu to reveal Register submenu
            WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountMenu));
            actions.moveToElement(account).perform();

            // Small pause to let submenu appear
            Thread.sleep(1000);

            WebElement register = wait.until(ExpectedConditions.elementToBeClickable(registerLink));
            register.click();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void enterUsername(String username) {
        By usernameField = By.id("reg_username");
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(usernameField));
        field.clear();
        field.sendKeys(username);
    }

    public void enterEmail(String email) {
        By emailField = By.id("reg_email");
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(emailField));
        field.clear();
        field.sendKeys(email);
    }

    public void enterPassword(String password) {
        By passwordField = By.id("reg_password");
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(passwordField));
        field.clear();
        field.sendKeys(password);
    }
}
