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
@DisplayName("Тесты входа")
public class LoginTest extends BaseTest {
    private User testUser;

    @BeforeEach
    @Step("Создание тестового пользователя через API")
    public void createUser() {
        testUser = UserApi.createTestUser();
    }

    @AfterEach
    @Step("Удаление тестового пользователя")
    public void cleanup() {
        UserApi.deleteUser();
    }

    @Test
    @DisplayName("Вход через кнопку 'Войти в аккаунт' на главной")
    @Description("Проверка входа через главную страницу")
    public void testLoginViaMainPageButton() {
        homePage.open();
        homePage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        wait.until(ExpectedConditions.urlContains("https://qa-stellarburgers.education-services.ru/"));
        assertTrue(driver.getCurrentUrl().contains("qa-stellarburgers.education-services.ru"));
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверка входа через личный кабинет")
    public void testLoginViaPersonalAccount() {
        homePage.open();
        homePage.clickPersonalAccount();
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        wait.until(ExpectedConditions.urlContains("https://qa-stellarburgers.education-services.ru/"));
        assertTrue(driver.getCurrentUrl().contains("qa-stellarburgers.education-services.ru"));
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа через ссылку на странице регистрации")
    public void testLoginViaRegistrationForm() {
        registrationPage.open();
        registrationPage.clickLoginLink();
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        wait.until(ExpectedConditions.urlContains("https://qa-stellarburgers.education-services.ru/"));
        assertTrue(driver.getCurrentUrl().contains("qa-stellarburgers.education-services.ru"));
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа через ссылку на странице восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        wait.until(ExpectedConditions.urlContains("https://qa-stellarburgers.education-services.ru/"));
        assertTrue(driver.getCurrentUrl().contains("qa-stellarburgers.education-services.ru"));
    }
}