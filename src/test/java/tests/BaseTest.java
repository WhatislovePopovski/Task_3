package tests;

import config.DriverConfig;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;  // Добавлено поле wait
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected RegistrationPage registrationPage;
    protected ForgotPasswordPage forgotPasswordPage;
    protected AccountPage accountPage;

    @BeforeEach
    @Step("Инициализация браузера: {browser}")
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverConfig.getDriver(browser);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));  // Инициализация wait

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        registrationPage = new RegistrationPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        accountPage = new AccountPage(driver);
    }

    @AfterEach
    @Step("Закрытие браузера")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        DriverConfig.quitDriver();
    }
}