package dev.tests.pages;

import dev.tests.base.BasePage;
import dev.tests.models.DeathApplication;
import org.openqa.selenium.By;

public class DeathDataPage extends BasePage {

    private final By deathDateInput = By.xpath("//input[@id=//label[text()='Дата смерти']/@for]");
    private final By deathPlaceInput = By.xpath("//input[@id=//label[text()='Место смерти']/@for]");

    public void fillDeathData(DeathApplication deathApplication) {
        driver.findElement(deathDateInput).sendKeys(deathApplication.deathDate());
        driver.findElement(deathPlaceInput).sendKeys(deathApplication.deathPlace());
    }
}
