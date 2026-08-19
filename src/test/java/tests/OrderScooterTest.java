package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pageobjects.MainPage;
import pageobjects.OrderPageAboutRent;
import pageobjects.OrderPageAboutUser;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderScooterTest {
    private WebDriver driver;

    private final String buttonLocation; // "top" или "bottom"
    private final String name;
    private final String lastName;
    private final String address;
    private final String subwayStation;
    private final String phone;
    private final String date;
    private final String rentDuration;
    private final String color;
    private final String comment;

    public OrderScooterTest(String buttonLocation, String name, String lastName, String address,
                            String subwayStation, String phone, String date, String rentDuration,
                            String color, String comment) {
        this.buttonLocation = buttonLocation;
        this.name = name;
        this.lastName = lastName;
        this.address = address;
        this.subwayStation = subwayStation;
        this.phone = phone;
        this.date = date;
        this.rentDuration = rentDuration;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData() {
        return new Object[][] {
                {"top", "Ян", "Петров", "ул. Ленина, д. 5, кв. 12", "Сокольники", "89991112233", "14.08.2026", "сутки", "чёрный", "Позвонить заранее"},
                {"bottom", "Ольга", "Смирнова", "пр. Мира, д. 40, оф. 4", "Черкизовская", "+79992223344", "14.08.2026", "двое суток", "серый", ""}
        };
    }

    @Before
    public void setup() {
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

        org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();
        java.util.Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("safebrowsing.enabled", false);
        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");

        driver = new org.openqa.selenium.chrome.ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }


    @Test
    public void checkScooterOrderingFlow() {
        MainPage mainPage = new MainPage(driver);
        OrderPageAboutUser userPage = new OrderPageAboutUser(driver);
        OrderPageAboutRent rentPage = new OrderPageAboutRent(driver);

        mainPage.acceptCookies();

        if ("top".equals(buttonLocation)) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        userPage.fillUserForm(name, lastName, address, subwayStation, phone);

        rentPage.fillRentFormAndConfirm(date, rentDuration, color, comment);

        String actualPopupText = rentPage.getPopupHeaderText();

        assertTrue("Окно успешного заказа не появилось или текст некорректен!",
                actualPopupText.contains("Заказ оформлен"));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}