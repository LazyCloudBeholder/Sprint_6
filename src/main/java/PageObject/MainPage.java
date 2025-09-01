package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    private final WebDriver driver;

    //Локатор кнопки "Заказать"(верхняя)
    private final By orderButton1 = By.xpath(".//button[@class ='Button_Button__ra12g']");
    //Локатор кнопки "Заказать"(нижняя)
    private final By orderButton2 = By.xpath("//*[@id='root']/div/div/div[4]/div[2]/div[5]/button");
    //Локатор места с вопросами
    private final By FAQPlace = By.xpath(".//div[@class ='Home_FourPart__1uthg']");
    //Локатор вопроса о стоимости
    private final By costQuestion = By.xpath(".//div[text() ='Сколько это стоит? И как оплатить?']");
    //Локатор ответа о стоимости
    private final By costQuestionAnswer = By.xpath(".//p[text() ='Сутки — 400 рублей. Оплата курьеру — наличными или картой.']");
    //Локатор вопроса про несколько самокатов
    private final By severalSamokatsQuestion = By.xpath(".//div[text() ='Хочу сразу несколько самокатов! Так можно?']");
    //Локатор ответа на вопрос про несколько самокатов
    private final By severalSamokatQuestionAnswer = By.xpath(".//p[contains(text(),'один заказ — один самокат')]");
    //Локатор вопроса про время аренды
    private final By rentTimeQuestion = By.xpath(".//div[text() ='Как рассчитывается время аренды?']");
    //Локатор ответа на вопрос про время аренды
    private final By rentTimeQuestionAnswer = By.xpath(".//p[contains(text(),'Отсчёт времени аренды начинается с момента')]");
    // Локатор вопроса про заказ сегодня
    private final By orderTodayQuestion = By.xpath(".//div[text() ='Можно ли заказать самокат прямо на сегодня?']");
    //Локатор ответа на вопрос про заказ сегодня
    private final By orderTodayQuestionAnswer = By.xpath(".//p[contains(text(),'начиная с завтрашнего дня')]");
    //Локатор вопроса про возвращение заказа не вовремя
    private final By returnNotInTimeQuestion = By.xpath(".//div[text() ='Можно ли продлить заказ или вернуть самокат раньше?']");
    //Локатор ответа на вопрос про возвращение заказа не вовремя
    private final By returnNotInTimeQuestionAnswer = By.xpath(".//p[contains(text(),'Пока что нет! Но если что-то срочное')]");
    //Локатор вопроса про зарядку
    private final By chargerQuestion = By.xpath(".//div[text() ='Вы привозите зарядку вместе с самокатом?']");
    //Локатор ответа на вопрос про зарядку
    private final By chargerQuestionAnswer = By.xpath(".//p[contains(text(),'Самокат приезжает к вам с полной зарядкой.')]");
    //Локатор вопроса про отмену заказа
    private final By cancelOrderQuestion = By.xpath(".//div[text() ='Можно ли отменить заказ?']");
    //Локатор ответа на вопрос про отмену заказа
    private final By cancelOrderQuestionAnswer = By.xpath(".//p[contains(text(),'Да, пока самокат не привезли.')]");
    //Локатор вопроса про область доставки
    private final By areaOrderQuestion = By.xpath(".//div[text() ='Я жизу за МКАДом, привезёте?']");
    //Локатор ответа на вопрос про область доставки
    private final By areaOrderQuestionAnswer = By.xpath(".//p[contains(text(),'Всем самокатов! И Москве, и Московской области.')]");

    public MainPage(WebDriver driver){
        this.driver = driver;
    }
    public void clickOrderButton(int buttonNumber){
        if(buttonNumber == 1){
            driver.findElement(orderButton1).click();
        }
        else{
            WebElement element = driver.findElement(orderButton2);
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
            element.click();
        }
    }
    public void open(){
        driver.get("https://qa-scooter.praktikum-services.ru");
    }

    public void moveToFAQ(){
        WebElement element = driver.findElement(FAQPlace);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void clickCostQuestion(){
       driver.findElement(costQuestion).click();
    }

    public boolean costQuestionAnswerIsDisplayed(){
        return driver.findElement(costQuestionAnswer).isDisplayed();
    }

    public void clickSeveralSamokatQuestion(){
        driver.findElement(severalSamokatsQuestion).click();
    }
    public boolean severalSamokatQuestionAnswer(){
        return driver.findElement(severalSamokatQuestionAnswer).isDisplayed();
    }
    public void clickRentTimeQuestion(){
        driver.findElement(rentTimeQuestion).click();
    }
    public boolean rentTimeQuestionAnswerIsDisplayed(){
        return driver.findElement(rentTimeQuestionAnswer).isDisplayed();
    }
    public void clickOrderTodayQuestion(){
        driver.findElement(orderTodayQuestion).click();
    }
    public boolean orderTodayQuestionIsDisplayed(){
        return driver.findElement(orderTodayQuestionAnswer).isDisplayed();
    }
    public void clickReturnNotInTimeQuestion(){
        driver.findElement(returnNotInTimeQuestion).click();
    }
    public boolean returnNotInTimeQuestionAnswerIsDisplayed(){
        return driver.findElement(returnNotInTimeQuestionAnswer).isDisplayed();
    }

    public void clickChargerQuestion(){
        driver.findElement(chargerQuestion).click();
    }
    public boolean chargerQuesionAnswerIsDisplayed(){
        return driver.findElement(chargerQuestionAnswer).isDisplayed();
    }
    public void clickCancelOrderQuestion(){
        driver.findElement(cancelOrderQuestion).click();
    }
    public boolean cancelOrderQuestionAnswerIsDisplayed(){
        return driver.findElement(cancelOrderQuestionAnswer).isDisplayed();
    }
    public void clickAreaOrderQuestion(){
        driver.findElement(areaOrderQuestion).click();
    }
    public boolean areaOrderQuestionAnswerIsDisplayed(){
        return driver.findElement(areaOrderQuestionAnswer).isDisplayed();
    }
}
