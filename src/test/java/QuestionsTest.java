import PageObject.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class QuestionsTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp(){
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.moveToFAQ();
    }

    @AfterEach
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void costQuestionTest(){
        mainPage.clickCostQuestion();
        assertTrue(mainPage.costQuestionAnswerIsDisplayed(),"Ответ не отображается");
    }

    @Test
    public void severalSamokatsQuestionTest(){
        mainPage.clickSeveralSamokatQuestion();
        assertTrue(mainPage.severalSamokatQuestionAnswer(),"Ответ не отображается");
    }
    @Test
    public void rentTimeQuestionTest(){
        mainPage.clickRentTimeQuestion();
        assertTrue(mainPage.rentTimeQuestionAnswerIsDisplayed(),"Ответ не отображается");
    }

    @Test
    public void orderTodayQuestionTest(){
        mainPage.clickOrderTodayQuestion();
        assertTrue(mainPage.orderTodayQuestionIsDisplayed(),"Ответ не отображается");
    }

    @Test
    public void returnNotInTimeQuestionTest(){
        mainPage.clickReturnNotInTimeQuestion();
        assertTrue(mainPage.returnNotInTimeQuestionAnswerIsDisplayed(),"Ответ не отображается");
    }

    @Test
    public void chargerQuestionTest(){
        mainPage.clickChargerQuestion();
        assertTrue(mainPage.chargerQuesionAnswerIsDisplayed(),"Ответ не отображается");
    }

    @Test
    public void cancelOrderQuestionTest(){
        mainPage.clickCancelOrderQuestion();
        assertTrue(mainPage.cancelOrderQuestionAnswerIsDisplayed(),"Ответ не отображается");
    }

    @Test
    public void areaOrderQuestionTest(){
        mainPage.clickAreaOrderQuestion();
        assertTrue(mainPage.areaOrderQuestionAnswerIsDisplayed(),"Ответ не отображается");
    }

}
