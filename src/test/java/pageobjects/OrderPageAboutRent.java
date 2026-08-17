package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPageAboutRent {
    private WebDriver driver;

    private By inputDeliveryDate = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private By selectRentDropdown = By.className("Dropdown-control");
    private By checkboxBlackColor = By.id("black");
    private By checkboxGreyColor = By.id("grey");
    private By inputComment = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    private By orderButtonFinal = By.xpath(".//button[text()='Заказать' and contains(@class, 'Button_Middle')]");

    private By confirmYesButton = By.xpath(".//button[text()='Да']");
    private By orderCreatedPopupHeader = By.className("Order_ModalHeader__3FDaJ");

    public OrderPageAboutRent(WebDriver driver) {
        this.driver = driver;
    }

    public void fillRentFormAndConfirm(String date, String rentDuration, String color, String comment) {
        driver.findElement(inputDeliveryDate).sendKeys(date);
        driver.findElement(inputDeliveryDate).sendKeys(Keys.ENTER);

        driver.findElement(selectRentDropdown).click();
        By rentDurationOption = By.xpath(".//div[@class='Dropdown-menu']/div[text()='" + rentDuration + "']");
        driver.findElement(rentDurationOption).click();

        if ("чёрный".equals(color)) {
            driver.findElement(checkboxBlackColor).click();
        } else if ("серый".equals(color)) {
            driver.findElement(checkboxGreyColor).click();
        }
        driver.findElement(inputComment).sendKeys(comment);

        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(orderButtonFinal));
        driver.findElement(orderButtonFinal).click();

        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(confirmYesButton));
        driver.findElement(confirmYesButton).click();
    }

    public String getPopupHeaderText() {
        new WebDriverWait(driver, 8).until(ExpectedConditions.visibilityOfElementLocated(orderCreatedPopupHeader));
        return driver.findElement(orderCreatedPopupHeader).getText();
    }
}
