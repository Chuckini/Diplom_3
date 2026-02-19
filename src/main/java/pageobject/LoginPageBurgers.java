package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPageBurgers {
    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPageBurgers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //Локаторы
    //Поле Email
    private By emailInput = By.cssSelector("input[name='name']");

    //Поле пароль
    private By passwordInput = By.cssSelector("input[type='password']");


    //Кнопка Войти
    private final By loginButton = By.xpath("//button[text()='Войти']");


    //Зарегистрироваться
    private By registerLink = By.cssSelector("a[href='/register']");

    //Восстановить пароль
    private By restorePasswordButton =
            By.cssSelector("a[href*='forgot-password']");

    //кнопка оформить заказ
    private By orderButton = By.xpath("//button[.='Оформить заказ']");

    //Метод клик, ввод значения в поле Email
    @Step("Ввести email: {email}")
    public void enterEmail(String email) {
        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);
    }


    //Метод клик, ввод значения в поле Пароль
    @Step("Ввести пароль")
    public void enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }



    //Метод клик на кнопку Войти
    @Step("Нажать кнопку «Войти»")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    //Метод клик на кнопку Зарегистрироваться
    @Step("Нажать ссылку «Зарегистрироваться»")
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    //Метод клик на кнопку Восcтановить пароль
    @Step("Нажать кнопку «Восстановить пароль»")
    public void clickRestorePasswordButton() {
        driver.findElement(restorePasswordButton).click();
    }

    @Step("Дождаться загрузки главной страницы")
    public void waitForMainPageToLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton));
    }

    //Метод ожидание загрузки страницы авторизации
    @Step("Дождаться загрузки страницы авторизации")
    public void waitForLoginPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(emailInput));

    }

}
