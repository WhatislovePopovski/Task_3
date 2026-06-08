package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileText = By.xpath("//a[text()='Профиль']");
    private final By accountTitle = By.xpath("//div[contains(@class, 'Account')]");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку 'Выход'")
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        driver.findElement(logoutButton).click();
    }

    @Step("Проверить, что открыта страница аккаунта")
    public boolean isAccountPageDisplayed() {
        try {
            // Проверяем наличие кнопки "Выход" (главный признак страницы аккаунта)
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)) != null;
        } catch (Exception e) {
            return false;
        }
    }
}