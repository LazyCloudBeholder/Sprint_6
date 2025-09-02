import PageObject.MainPage;
import PageObject.OrderPageSamokat;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;

    @ParameterizedTest
    @MethodSource("formDataProvider")
    public void orderTest(int buttonNumber, String name, String surname, String address, String number, int metroNumber, String date, int rentTime,String color, String comment) {
    //В браузере Chrome возникает баг, в FireFox всё работает
    driver = new ChromeDriver();
    MainPage mainPage = new MainPage(driver);
    OrderPageSamokat orderPageSamokat = new OrderPageSamokat(driver);
    mainPage.open();
    mainPage.clickOrderButton(buttonNumber);
    orderPageSamokat.fillFirstOrderForm(name, surname, address, number, metroNumber);
    orderPageSamokat.clickNextButton();
    orderPageSamokat.fillSecondOrderForm(date, rentTime, color, comment);
    orderPageSamokat.clickOrderButton();
    orderPageSamokat.confirmOrder();
    assertTrue(orderPageSamokat.orderConfirmedIsDisplayed(),"Заказ не подтверждён");
    }

    @AfterEach
    public void tearDown(){
        driver.quit();
    }


    private static Stream<Arguments> formDataProvider() {
        return Stream.of(
                Arguments.of(1,"Олег","Клюев", "Пушкина 10", "88005553535", 1,"30.02.2026", 1,"grey","Без комментариев"),
                Arguments.of(2,"Алексей", "Ширшов","Ломоносова 25","89113045655", 2,"22.04.1945", 2,"black","С комментариями")
        );
    }



}
