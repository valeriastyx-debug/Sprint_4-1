package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private WebDriver driver;

    private By topOrderButton = By.xpath(".//div[contains(@class, 'Header')]//button[text()='Заказать']");
    private By bottomOrderButton = By.xpath(".//div[contains(@class, 'Home_ThirdPart')]//button[text()='Заказать']");
    private By cookieButton = By.id("rcc-confirm-button");

    private By firstQuestionHeading = By.id("accordion__heading-0");

    public By getQuestionHeadingLocator(int index) {
        return By.id("accordion__heading-" + index);
    }

    public By getAnswerPanelLocator(int index) {
        return By.id("accordion__panel-" + index);
    }

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void acceptCookies() {
        try {
            new WebDriverWait(driver, 3).until(ExpectedConditions.elementToBeClickable(cookieButton));
            driver.findElement(cookieButton).click();
        } catch (Exception e) {
        }
    }

    public void clickTopOrderButton() {
        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(topOrderButton));
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        WebElement element = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(bottomOrderButton));
        element.click();
    }

    public void scrollToFAQ() {
        new WebDriverWait(driver, 10).until(ExpectedConditions.presenceOfElementLocated(firstQuestionHeading));
        WebElement element = driver.findElement(firstQuestionHeading);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public void clickQuestion(int index) {
        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(getQuestionHeadingLocator(index)));
        driver.findElement(getQuestionHeadingLocator(index)).click();
    }

    public String getAnswerText(int index) {
        new WebDriverWait(driver, 5).until(ExpectedConditions.visibilityOfElementLocated(getAnswerPanelLocator(index)));
        return driver.findElement(getAnswerPanelLocator(index)).getText();
    }
}