package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SignUpPageBurgers {
    private WebDriver driver;

    public SignUpPageBurgers(WebDriver driver) {
        this.driver = driver;
    }
        //Локаторы
        //Поле Имя
        private By nameInput = By.cssSelector("input[name='name']");

        //Поле Email
        private By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");

        //Поле Пароль
        private By passwordInput =
                By.cssSelector("input[type='password']");

        //Кнопка Зарегистрироваться
        By registerButton =
                By.cssSelector("form button");

        //Кнопка Войти
        By loginLink =
                By.cssSelector("a[href='/login']");

        //Сообщение о некорректном пароле
        private By passwordError = By.xpath("//form//fieldset[3]//div[.//input[@type='password']]//p");


    // Метод ввод значения поле Имя
        @Step("Ввести имя пользователя: {name}")
        public void enterName(String name) {
            driver.findElement(nameInput).clear();
            driver.findElement(nameInput).sendKeys(name);
        }

        //Метод ввод значения поле Email
        @Step("Ввести email пользователя: {email}")
        public void enterEmail(String email) {
            driver.findElement(emailInput).clear();
            driver.findElement(emailInput).sendKeys(email);
        }

        //Метод ввод значения поле Пароль
        @Step("Ввести пароль пользователя")
        public void enterPassword(String password) {
            driver.findElement(passwordInput).clear();
            driver.findElement(passwordInput).sendKeys(password);
        }

        //Метод заполнения всех полей
        @Step("Заполнить все поля регистрации")
        public void fillAllFields(String name, String email, String password) {
            enterName(name);
            enterEmail(email);
            enterPassword(password);
        }

       //Метод клик на кнопку Зарегистрироваться
        @Step("Нажать кнопку «Зарегистрироваться»")
        public void clickRegisterButton() {
            driver.findElement(registerButton).click();
        }

        //Метод скролл до элемента
        @Step("Прокрутить страницу к элементу")
        public void  scrollToElement(By locator) {
            WebElement webElement = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", webElement);
        }

        //Метод клик на кнопку Войти
        @Step("Нажать ссылку «Войти»")
        public void clickLoginLink() {
            driver.findElement(loginLink).click();

        }

    @Step("Проверить, что отображается ошибка пароля")
    public boolean isPasswordErrorDisplayed() {
        return driver.findElement(passwordError).isDisplayed();
    }

    @Step("Получить текст ошибки пароля")
    public String getPasswordErrorText() {
        return driver.findElement(passwordError).getText();
    }
}