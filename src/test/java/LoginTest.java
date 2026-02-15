import api.UserApi;
import constants.Urls;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testdata.TestUser;
import testdata.TestUserFactory;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class LoginTest extends BaseTest {
    private TestUser user;
    //Создаем нового пользователя
    @Before
    public void createUser() {
        user = TestUserFactory.validUser();
        UserApi.createUser(user);
    }

    @Test
    @DisplayName("Вход: по кнопке «Войти в аккаунт» на главной")
    public void shouldLoginFromMainLoginButton() {
        homePage.clickLoginButton();
        loginPage.enterEmail(user.getEmail());
        loginPage.enterPassword(user.getPassword());
        loginPage.clickLoginButton();
        loginPage.waitForMainPageToLoad();
        //Проверяем переход на главную страницу
        assertEquals(Urls.BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void shouldLoginViaLoginButtonOnMainPage() {
    homePage.clickPersonalAccountButton();
    loginPage.enterEmail(user.getEmail());
    loginPage.enterPassword(user.getPassword());
    loginPage.clickLoginButton();
    loginPage.waitForMainPageToLoad();
     assertEquals(Urls.BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Вход через кнопку «Зарегистрироваться» в форме регистрации")
    public void shouldLoginViaLoginButtonOnRegistrationForm() {
        homePage.clickPersonalAccountButton();
        loginPage.clickRegisterLink();
        signUpPage.clickLoginLink();
        loginPage.enterEmail(user.getEmail());
        loginPage.enterPassword(user.getPassword());
        loginPage.clickLoginButton();
        loginPage.waitForMainPageToLoad();
        assertEquals(Urls.BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Вход через кнопку «Восстановить пароль» в форме восстановления пароля")
    public void shouldLoginViaLoginButtonOnForgotPasswordForm() {
        homePage.clickPersonalAccountButton();
        loginPage.clickRestorePasswordButton();
        forgotPassword.clickLoginLink();
        loginPage.enterEmail(user.getEmail());
        loginPage.enterPassword(user.getPassword());
        loginPage.clickLoginButton();
        loginPage.waitForMainPageToLoad();
        assertEquals(Urls.BASE_URL, driver.getCurrentUrl());
    }
}
