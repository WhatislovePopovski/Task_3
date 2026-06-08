package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(AllureJunit5.class)
@DisplayName("Тесты конструктора")
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверка перехода к разделу с булками")
    public void testGoToBunsSection() {
        homePage.open();

        // Кликаем на раздел "Соусы" и ждём его активации
        homePage.clickSaucesSection();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//div[contains(@class, 'tab_tab_type_current')]"),
                "Соусы"
        ));

        // Кликаем на раздел "Булки" и ждём его активации
        homePage.clickBunsSection();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//div[contains(@class, 'tab_tab_type_current')]"),
                "Булки"
        ));

        assertEquals("Булки", homePage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверка перехода к разделу с соусами")
    public void testGoToSaucesSection() {
        homePage.open();

        homePage.clickSaucesSection();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//div[contains(@class, 'tab_tab_type_current')]"),
                "Соусы"
        ));

        assertEquals("Соусы", homePage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверка перехода к разделу с начинками")
    public void testGoToFillingsSection() {
        homePage.open();

        homePage.clickFillingsSection();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//div[contains(@class, 'tab_tab_type_current')]"),
                "Начинки"
        ));

        assertEquals("Начинки", homePage.getActiveSectionText());
    }
}