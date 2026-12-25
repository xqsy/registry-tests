package dev.tests.elements;

import dev.tests.driver.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminTable {

    private final WebDriver driver = WebDriverManager.getDriver();

    private final By table = By.xpath("//table");
    private final By firstRow = By.xpath("./tr[1]");
    private final By statusCell = By.xpath("./td[5]");
    private final By approveButton = By.xpath("./td[6]/div/button[1]");
    private final By rejectButton = By.xpath("./td[6]/div/button[2]");

    private WebElement getRootElement() {
        return driver.findElement(table);
    }

    private WebElement getFirstRow() {
        return getRootElement().findElement(firstRow);
    }

    public String getApplicationStatus() {
        return getFirstRow().findElement(statusCell).getText();
    }

    public void approveApplication() {
        getFirstRow().findElement(approveButton).click();
    }

    public void rejectApplication() {
        getFirstRow().findElement(rejectButton).click();
    }
}
