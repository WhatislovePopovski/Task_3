package tests;

import api.UserApi;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit5.AllureJunit5;
import models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(AllureJunit5.class)
@DisplayName("Тесты регистрации")
public class RegistrationTest extends BaseTest {
    private User testUser;

    @AfterEach
    @Step("Удаление тестового пользователя")
    public void cleanup() {
        if (testUser != null) {
            UserApi.deleteUser();
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешной регистрации с валидными данными")
    public void testSuccessfulRegistration() {
        String uniqueId = String.valueOf(System.currentTimeMillis());
        String email = "user_" + uniqueId + "@test.com";
        String password = "password123";
        String name = "Test User";

        testUser = new User(email, password, name);

        registrationPage.open();
        registrationPage.register(name, email, password);

        assertTrue(loginPage.isLoginPageDisplayed(),
                "Страница логина не открылась после успешной регистрации");
    }

    @Test
    @DisplayName("Ошибка при коротком пароле")
    @Description("Проверка ошибки при пароле менее 6 символов")
    public void testShortPasswordError() {
        registrationPage.open();
        registrationPage.register("Test User", "test@test.com", "123");

        assertTrue(registrationPage.isErrorMessageDisplayed(),
                "Сообщение об ошибке не отобразилось при коротком пароле");
        assertEquals("Некорректный пароль", registrationPage.getErrorMessage(),
                "Текст ошибки не соответствует ожидаемому");
    }
}