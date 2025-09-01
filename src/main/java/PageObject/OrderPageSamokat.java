package PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPageSamokat {
    private final WebDriver driver;


    //Локатор поля ввода имени
    private final By nameInput = By.xpath(".//input[@placeholder = '* Имя']");
    //Локатор поля ввода фамилии
    private final By surnameInput = By.xpath(".//input[@placeholder = '* Фамилия']");
    //Локатор поля ввода адреса
    private final By addressInput = By.xpath(".//input[@placeholder = '* Адрес: куда привезти заказ']");
    //Локатор поля ввода метро
    private final By metroInput = By.xpath(".//input[@placeholder = '* Станция метро']");
    //Локатор выбора метро1
    private final By metroSelect1 = By.xpath(".//div[text() ='Черкизовская']");
    //Локатор выбора метро2
    private final By metroSelect2 = By.xpath(".//div[text() ='Сокольники']");
    //Локатор поля ввода телефона
    private final By numberInput = By.xpath(".//input[@placeholder = '* Телефон: на него позвонит курьер']");
    //Локатор кнопки "Далее"
    private final By nextButton = By.xpath(".//button[text() ='Далее']");
    //Локатор ввода даты
    private final By dateInput = By.xpath(".//input[@placeholder = '* Когда привезти самокат']");
    // Локатор стрелки времени аренды
    private final By rentTimeArrow = By.xpath(".//span[@class = 'Dropdown-arrow']");
    //Локатор выбора времени аренды
    private final By rentTimeSelect1 = By.xpath(".//div[text() ='сутки']");
    //Локатор выбора времени аренды
    private final By rentTimeSelect2 = By.xpath(".//div[text() ='двое суток']");
    //Локатор выбора цвета "серая безысходность"
    private final By colorGreyBox = By.xpath(".//input[@id = 'grey']");
    //Локатор выбора цвета "серая безысходность"
    private final By colorBlackBox = By.xpath(".//input[@id = 'black']");
    //Локатор ввода комментария
    private final By commentInput = By.xpath(".//input[@placeholder = 'Комментарий для курьера']");
    //Локатор кнопки Заказать
    private final By orderButton = By.xpath(".//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");
    //Локатор кнопки Да(подтвердить заказ)
    private final By yesButton = By.xpath(".//button[text() = 'Да']");
    //Локатор надписи "Заказ оформлен"
    private final By orderConfirmed = By.xpath(".//div[text()='Заказ оформлен']");

    public OrderPageSamokat(WebDriver driver){
        this.driver = driver;
    }

    public void inputName(String name){
        driver.findElement(nameInput).sendKeys(name);
    }
    public void inputSurname(String surname){
        driver.findElement(surnameInput).sendKeys(surname);
    }
    public void inputAddress(String address){
        driver.findElement(addressInput).sendKeys(address);
    }
    public void clickAndSelectMetro(int metroNumber){
        driver.findElement(metroInput).click();
        selectMetro(metroNumber);
    }
    public void selectMetro(int metroNumber){
        if(metroNumber == 1){driver.findElement(metroSelect1).click();}
        else {driver.findElement(metroSelect2).click();}
    }
    public void inputNumber(String number){
        driver.findElement(numberInput).sendKeys(number);
    }
    public void clickNextButton(){
        driver.findElement(nextButton).click();
    }
    public void inputDate(String date){
        driver.findElement(dateInput).sendKeys(date);
    }
    public void selectRentTime(int rentTime){
        if (rentTime== 1) {driver.findElement(rentTimeSelect1).click();}
        else {driver.findElement(rentTimeSelect2).click();}
    }
    public void clickAndSelectRentTime(int rentTime){
        driver.findElement(rentTimeArrow).click();
        selectRentTime(rentTime);
    }
    public void clickColorBox(String color){
        if (color.equals("grey")){driver.findElement(colorGreyBox).click();}
        else {driver.findElement(colorBlackBox).click();}
    }

    public void inputComment(String comment){
        driver.findElement(commentInput).sendKeys(comment);
    }
    public void clickOrderButton(){
        driver.findElement(orderButton).click();
    }

    public void confirmOrder(){
        driver.findElement(yesButton).click();
    }
    public boolean orderConfirmedIsDisplayed(){
        return driver.findElement(orderConfirmed).isDisplayed();
    }
    public void fillFirstOrderForm(String name, String surname, String address, String number, int metroNumber){
        inputName(name);
        inputSurname(surname);
        inputAddress(address);
        clickAndSelectMetro(metroNumber);
        inputNumber(number);
    }
    public void fillSecondOrderForm(String date,int rentTime,String color, String comment){
        inputDate(date);
        clickAndSelectRentTime(rentTime);
        clickColorBox(color);
        inputComment(comment);
    }

}
