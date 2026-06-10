package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(AllureJunit5.class)
@DisplayName("Тесты конструктора")
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверка перехода к разделу с булками")
    public void testGoToBunsSection() {
        homePage.open();

        homePage.clickSaucesSection();
        homePage.waitForSectionActive("Соусы");

        homePage.clickBunsSection();
        homePage.waitForSectionActive("Булки");

        assertEquals("Булки", homePage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверка перехода к разделу с соусами")
    public void testGoToSaucesSection() {
        homePage.open();

        homePage.clickSaucesSection();
        homePage.waitForSectionActive("Соусы");

        assertEquals("Соусы", homePage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверка перехода к разделу с начинками")
    public void testGoToFillingsSection() {
        homePage.open();

        homePage.clickFillingsSection();
        homePage.waitForSectionActive("Начинки");

        assertEquals("Начинки", homePage.getActiveSectionText());
    }
}