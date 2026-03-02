package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


//класс домашней страницы Бургерной
public class HomePageBurgers {
    private WebDriver driver;

    public HomePageBurgers(WebDriver driver) {
        this.driver = driver;
    }

    //Локаторы
    //Кнопка Личный кабинет в шапке страницы
    private By personalAccountButton = By.cssSelector("a[href='/account']");

    //Кнопка Войти в аккаунт
    private By loginButton = By.xpath("//button[.='Войти в аккаунт']");

    //Кнопка конструктора Булки
    By bunsTab = By.xpath("//span[text()='Булки']/parent::div");

    // Заголовок раздела Булки
    private By bunsSectionTitle = By.xpath("//h2[text()='Булки']");

    //Кнопка конструктора Соусы
    private By saucesTab = By.xpath("//span[text()='Соусы']/parent::div");

    // Заголовок раздела Соусы
    By getSaucesTitle = By.xpath("//h2[text()='Соусы']");

    //Кнопка конструктора Начинки
    By fillingsTab = By.xpath("//span[text()='Начинки']/parent::div");

    // Заголовок раздела Начинки
    private By fillingsSectionTitle = By.xpath("//h2[text()='Начинки']");

    private By constructorHeader = By.xpath("//*[contains(text(),'Соберите бургер')]");

    //Метод клик на кнопку Войти в аккаунт
    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    //Метод клик на кнопку Личный кабинет
    @Step("Нажать кнопку «Личный кабинет»")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    //Метод клик на кнопку Булки
    @Step("Перейти в раздел «Булки»")
    public void clickBunsTab() {
        WebElement tab = driver.findElement(bunsTab);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", tab);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(bunsTab));

        tab.click();
    }

    // проверка, что раздел «Булки» отображается
    @Step("Проверить, что отображается раздел «Булки»")
    public boolean isBunsSectionDisplayed() {
        return driver.findElement(bunsSectionTitle).isDisplayed();
    }

    //Метод клик на кнопку Соусы
    @Step("Перейти в раздел «Соусы»")
    public void clickSaucesTab() {
        WebElement tab = driver.findElement(saucesTab);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", tab);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(saucesTab));

        tab.click();
    }

    //Метод проверка перехода в раздел соусы
    @Step("Проверить, что отображается раздел «Соусы»")
    public boolean isSaucesSectionDisplayed() {
        return driver.findElement(getSaucesTitle).isDisplayed();
    }

    //Метод клик на кнопку Начинки
    @Step("Перейти в раздел «Начинки»")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    //Метод проверка перехода в раздел Начинки
    @Step("Проверить, что отображается раздел «Начинки»")
    public boolean isFillingsSectionDisplayed() {
        return driver.findElement(fillingsSectionTitle).isDisplayed();
    }

    @Step("Дождаться загрузки главной страницы")
    public void waitForMainPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(constructorHeader));
    }

}
