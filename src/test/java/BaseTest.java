import constants.Urls;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.junit4.AllureJunit4;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestRule;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import pageobject.ForgotPasswordPage;
import pageobject.HomePageBurgers;
import pageobject.LoginPageBurgers;
import pageobject.SignUpPageBurgers;

public class BaseTest {

    protected WebDriver driver;
    protected ForgotPasswordPage forgotPassword;
    protected HomePageBurgers homePage;
    protected LoginPageBurgers loginPage;
    protected SignUpPageBurgers signUpPage;


    //метод для старта драйвера хром фокс
    @Before
    public void startDriverChrome() {
        ChromeOptions options = new ChromeOptions();

        WebDriverManager.chromedriver()
                .clearDriverCache()
                .clearResolutionCache()
                .driverVersion("142")
                .setup();

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        forgotPassword = new ForgotPasswordPage(driver);
        homePage = new HomePageBurgers(driver);
        loginPage = new LoginPageBurgers(driver);
        signUpPage = new SignUpPageBurgers(driver);
        //открыть домашнюю страницу
        driver.get(Urls.BASE_URL);
    }
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
