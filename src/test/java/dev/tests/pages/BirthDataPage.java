package dev.tests.pages;

import dev.tests.base.BasePage;
import dev.tests.models.BirthApplication;
import org.openqa.selenium.By;

public class BirthDataPage extends BasePage {

    private final By birthPlaceInput = By.xpath("//input[@id=//label[text()='Место рождения']/@for]");
    private final By motherInput = By.xpath("//input[@id=//label[text()='Мать']/@for]");
    private final By fatherInput = By.xpath("//input[@id=//label[text()='Отец']/@for]");
    private final By grandmotherInput = By.xpath("//input[@id=//label[text()='Бабушка']/@for]");
    private final By grandfatherInput = By.xpath("//input[@id=//label[text()='Дедушка']/@for]");

    public void fillBirthData(BirthApplication birthApplication) {
        driver.findElement(birthPlaceInput).sendKeys(birthApplication.birthPlace());
        driver.findElement(motherInput).sendKeys(birthApplication.mother());
        driver.findElement(fatherInput).sendKeys(birthApplication.father());
        driver.findElement(grandmotherInput).sendKeys(birthApplication.grandmother());
        driver.findElement(grandfatherInput).sendKeys(birthApplication.grandfather());
    }
}
