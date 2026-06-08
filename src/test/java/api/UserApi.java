package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.User;
import static io.restassured.RestAssured.given;

public class UserApi {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";
    private static String accessToken;

    @Step("Создать пользователя через API")
    public static Response createUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(BASE_URL + "/api/auth/register");
    }

    @Step("Удалить пользователя через API")
    public static void deleteUser() {
        if (accessToken != null) {
            given()
                    .header("Authorization", accessToken)
                    .when()
                    .delete(BASE_URL + "/api/auth/user");
        }
    }

    @Step("Авторизовать пользователя через API")
    public static Response loginUser(User user) {
        Response response = given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(BASE_URL + "/api/auth/login");

        if (response.statusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
        }
        return response;
    }

    @Step("Создать и авторизовать тестового пользователя")
    public static User createTestUser() {
        String uniqueId = String.valueOf(System.currentTimeMillis());
        User user = new User(
                "test_" + uniqueId + "@test.com",
                "password123",
                "Test User"
        );

        Response response = createUser(user);
        if (response.statusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
        }
        return user;
    }
}