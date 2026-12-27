package dev.tests.driver;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class WebDriverManager {

    private static WebDriver driver;

    private WebDriverManager() {
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            driver = new ChromeDriver();

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            HasAuthentication authentication = (HasAuthentication) driver;
            authentication.register(() ->
                    new UsernameAndPassword(System.getenv("ZAGS_LOGIN"), System.getenv("ZAGS_PASSWORD")));
        }
        return driver;
    }

    public static void openURL() {
        driver.get("https://regoffice.senla.eu/");
    }

    public static void quitDriver() {
        if (driver != null ) {
            driver.quit();
            driver = null;
        }
    }
}
