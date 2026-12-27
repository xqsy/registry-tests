package dev.tests.base;

import dev.tests.driver.WebDriverManager;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    protected final WebDriver driver = WebDriverManager.getDriver();
}
