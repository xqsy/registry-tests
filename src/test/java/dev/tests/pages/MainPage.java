package dev.tests.pages;

import dev.tests.base.BasePage;
import org.openqa.selenium.By;

public class MainPage extends BasePage {

    private final By loginAsUserButton = By.xpath("//button[text()='Войти как пользователь']");
    private final By loginAsAdminButton = By.xpath("//button[text()='Войти как администратор']");

    public void loginAsUser() {
        driver.findElement(loginAsUserButton).click();
    }

    public void loginAsAdmin() {
        driver.findElement(loginAsAdminButton).click();
    }
}
