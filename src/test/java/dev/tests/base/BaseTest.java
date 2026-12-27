package dev.tests.base;

import dev.tests.driver.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    @BeforeEach
    public void setUp() {
        WebDriverManager.getDriver();
        WebDriverManager.openURL();
    }

    @AfterEach
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}
