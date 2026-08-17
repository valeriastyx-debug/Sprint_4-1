package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPageAboutUser {
    private WebDriver driver;

    private By inputName = By.xpath(".//input[@placeholder='* Имя']");
    private By inputLastName = By.xpath(".//input[@placeholder='* Фамилия']");
    private By inputAddress = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private By selectSubwayStation = By.className("select-search__input");
    private By inputPhoneNumber = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath(".//button[text()='Далее']");

    public OrderPageAboutUser(WebDriver driver) {
        this.driver = driver;
    }

    public void fillUserForm(String name, String lastName, String address, String stationName, String phone) {
        driver.findElement(inputName).sendKeys(name);
        driver.findElement(inputLastName).sendKeys(lastName);
        driver.findElement(inputAddress).sendKeys(address);
        driver.findElement(selectSubwayStation).click();
        driver.findElement(selectSubwayStation).sendKeys(stationName);

        By targetStation = By.xpath(".//div[text()='" + stationName + "']");

        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(targetStation));
        driver.findElement(targetStation).click();

        driver.findElement(inputPhoneNumber).sendKeys(phone);
        driver.findElement(nextButton).click();
    }
}
