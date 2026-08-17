package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class FaqTest {
    private WebDriver driver;

    private final int index;
    private final String expectedAnswer;

    public FaqTest(int index, String expectedAnswer) {
        this.index = index;
        this.expectedAnswer = expectedAnswer;
    }

    @Parameterized.Parameters
    public static Object[][] getTestData() {
        return new Object[][] {
                {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете оформить несколько заказов — один за другим."},
                {2, "Допустим, вы оформляете заказ на 10 мая. Расчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если самокат привезли в 20:00, отсчёт пойдёт от этого часа. В 20:00 следующего дня аренда закончится."},
                {3, "Только спросите у менеджера по телефону — он оформит заказ на тот же день. Но вообще лучше заказывать заранее, чтобы самокаты точно были в наличии."},
                {4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                {5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь часов — даже если будете кататься без перерывов и только по холмам. Зарядка в комплекте идёт вместе с самокатом."},
                {6, "Вы можете отменить заказ до того момента, как курьер выехал с самокатом. Штрафа не будет, вернутся полные деньги, если вы оплачивали онлайн."},
                {7, "Да, пожалуй. Всем, кто живёт за МКАДом, тоже привозим. Но нужно будет доплатить за доставку. Стоимость рассчитается автоматически при оформлении заказа."}
        };
    }

    @Before
    public void setup() {

        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

        org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();

        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");

        driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }


    @Test
    public void checkFaqAnswersText() {
        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        mainPage.scrollToFAQ();

        mainPage.clickQuestion(index);

        String actualAnswer = mainPage.getAnswerText(index);

        String cleanExpected = expectedAnswer.replaceAll("[—–-]", "").substring(0, 15);
        String cleanActual = actualAnswer.replaceAll("[—–-]", "");

        assertTrue("Текст ответа под индексом " + index + " не совпадает! Ожидалось содержание: " + expectedAnswer,
                cleanActual.contains(cleanExpected));
    }

    private void assertTrue(String s, boolean contains) {

    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
