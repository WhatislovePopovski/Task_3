package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileText = By.xpath("//a[text()='Профиль']");
    private final By accountContainer = By.xpath("//div[contains(@class, 'Account')]");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку 'Выход'")
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Проверить, что открыта страница аккаунта")
    public boolean isAccountPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)) != null;
    }

    @Step("Проверить, что кнопка 'Выход' отображается")
    public boolean isLogoutButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)) != null;
    }

    @Step("Дождаться загрузки страницы аккаунта")
    public void waitForAccountPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountContainer));
    }
}