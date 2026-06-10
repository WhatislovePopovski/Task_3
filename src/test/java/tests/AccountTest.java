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

        assertTrue(homePage.isHomePageDisplayed(), "Главная страница не загрузилась после входа");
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

        assertTrue(accountPage.isAccountPageDisplayed(),
                "Страница аккаунта не загрузилась - кнопка 'Выход' не найдена");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор через кнопку 'Конструктор'")
    @Description("Проверка перехода в конструктор из личного кабинета")
    public void testGoToConstructorFromAccount() {
        homePage.clickPersonalAccount();
        assertTrue(accountPage.isAccountPageDisplayed(), "Не удалось открыть страницу аккаунта");

        homePage.clickConstructor();

        assertTrue(homePage.isHomePageDisplayed(), "Конструктор не открылся после клика на кнопку 'Конструктор'");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор через логотип")
    @Description("Проверка перехода в конструктор через логотип")
    public void testGoToConstructorViaLogo() {
        homePage.clickPersonalAccount();
        assertTrue(accountPage.isAccountPageDisplayed(), "Не удалось открыть страницу аккаунта");

        homePage.clickLogo();

        assertTrue(homePage.isHomePageDisplayed(), "Конструктор не открылся после клика на логотип");
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверка выхода из аккаунта по кнопке 'Выйти'")
    public void testLogout() {
        homePage.clickPersonalAccount();
        assertTrue(accountPage.isAccountPageDisplayed(), "Не удалось открыть страницу аккаунта");

        accountPage.clickLogoutButton();

        assertTrue(loginPage.isLoginPageDisplayed(),
                "Страница логина не открылась после выхода из аккаунта");
    }
}