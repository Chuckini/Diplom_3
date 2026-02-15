import org.junit.Test;
import io.qameta.allure.junit4.DisplayName;
import static org.junit.Assert.assertTrue;


public class ConstructorNavigationTest extends BaseTest {

    //Булки
    @Test
    @DisplayName("Конструктор: переход на вкладку «Булки»")
    public void shouldSwitchToBunsSection() {
        homePage.clickSaucesTab();     // уйти с Булок
        homePage.clickBunsTab();
        assertTrue(homePage.isBunsSectionDisplayed());
    }

    //Соусы
    @Test
    @DisplayName("Конструктор: переход на вкладку «Соусы»")
    public void shouldSwitchToSaucesSection() {
        homePage.clickSaucesTab();    // перейти на Соусы
        assertTrue(homePage.isSaucesSectionDisplayed());
    }

    //Начинки
    @Test
    @DisplayName("Конструктор: переход на вкладку «Начинки»")
    public void shouldSwitchToFillingsSection() {
        homePage.clickFillingsTab();
        assertTrue(homePage.isFillingsSectionDisplayed());
    }
}
