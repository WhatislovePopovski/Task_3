package tests;

import api.UserApi;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit5.AllureJunit5;
import models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Тесты личного кабинета")
public class AccountTest extends BaseTest {
    private User testUser;

    @BeforeEach
    @Step("Создание и авторизация тестового пользователя")
    public void setupUser() {
        testUser = UserApi.createTestUser();

        homePage.open();
        homePage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
        wait.until(ExpectedConditions.urlContains("qa-stellarburgers.education-services.ru"));
    }

    @AfterEach
    @Step("Удаление тестового пользователя")
    public void cleanup() {
        UserApi.deleteUser();
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику")
    @Description("Проверка перехода в личный кабинет")
    public void testGoToPersonalAccount() {
        homePage.clickPersonalAccount();

        // Ждем изменения URL
        wait.until(ExpectedConditions.urlContains("/account"));

        // Дополнительная задержка для загрузки страницы
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверяем URL
        assertTrue(driver.getCurrentUrl().contains("/account"),
                "URL не содержит /account. Текущий URL: " + driver.getCurrentUrl());

        // Проверяем наличие кнопки "Выход"
        boolean isAccountPage = accountPage.isAccountPageDisplayed();
        assertTrue(isAccountPage, "Страница аккаунта не загрузилась или кнопка 'Выход' не найдена");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор через кнопку 'Конструктор'")
    @Description("Проверка перехода в конструктор из личного кабинета")
    public void testGoToConstructorFromAccount() {
        homePage.clickPersonalAccount();
        wait.until(ExpectedConditions.urlContains("/account"));

        homePage.clickConstructor();

        wait.until(ExpectedConditions.urlContains("qa-stellarburgers.education-services.ru"));
        assertTrue(driver.getCurrentUrl().contains("qa-stellarburgers.education-services.ru"));
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор через логотип")
    @Description("Проверка перехода в конструктор через логотип")
    public void testGoToConstructorViaLogo() {
        homePage.clickPersonalAccount();
        wait.until(ExpectedConditions.urlContains("/account"));

        homePage.clickLogo();

        wait.until(ExpectedConditions.urlContains("qa-stellarburgers.education-services.ru"));
        assertTrue(driver.getCurrentUrl().equals("https://qa-stellarburgers.education-services.ru/"));
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверка выхода из аккаунта по кнопке 'Выйти'")
    public void testLogout() {
        homePage.clickPersonalAccount();
        wait.until(ExpectedConditions.urlContains("/account"));

        // Небольшая пауза перед кликом
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        accountPage.clickLogoutButton();

        // Проверяем, что перенаправило на страницу логина
        wait.until(ExpectedConditions.urlContains("/login"));
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}