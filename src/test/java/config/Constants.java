package config;

public class Constants {

    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    public static final String HOME_PAGE = BASE_URL + "/";
    public static final String LOGIN_PAGE = BASE_URL + "/login";
    public static final String REGISTER_PAGE = BASE_URL + "/register";
    public static final String FORGOT_PASSWORD_PAGE = BASE_URL + "/forgot-password";
    public static final String ACCOUNT_PAGE = BASE_URL + "/account";

    public static final String API_BASE_URL = BASE_URL;
    public static final String API_REGISTER = API_BASE_URL + "/api/auth/register";
    public static final String API_LOGIN = API_BASE_URL + "/api/auth/login";
    public static final String API_USER = API_BASE_URL + "/api/auth/user";

    public static final int WAIT_TIMEOUT_SECONDS = 15;
    public static final int IMPLICIT_WAIT_SECONDS = 5;
}