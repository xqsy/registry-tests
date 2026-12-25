package dev.tests.pages;

import dev.tests.base.BasePage;
import dev.tests.models.MarriageApplication;
import org.openqa.selenium.By;

public class MarriageDataPage extends BasePage {

    private final By registrationDateInput = By.xpath("//input[@id=//label[text()='Дата регистрации']/@for]");
    private final By newLastNameInput = By.xpath("//input[@id=//label[text()='Новая фамилия']/@for]");
    private final By spouseLastNameInput = By.xpath("//input[@id=//label[text()='Фамилия супруга/и']/@for]");
    private final By spouseFirstNameInput = By.xpath("//input[@id=//label[text()='Имя супруга/и']/@for]");
    private final By spouseMiddleNameInput = By.xpath("//input[@id=//label[text()='Отчество супруга/и']/@for]");
    private final By spouseBirthDateInput = By.xpath("//input[@id=//label[text()='Дата рождения супруга/и']/@for]");
    private final By spousePassportNumberInput = By.xpath("//input[@id=//label[text()='Номер паспорта супруга/и']/@for]");

    public void fillMarriageData(MarriageApplication marriageApplication) {

        driver.findElement(registrationDateInput).sendKeys(marriageApplication.registrationDate());
        driver.findElement(newLastNameInput).sendKeys(marriageApplication.newLastName());
        driver.findElement(spouseLastNameInput).sendKeys(marriageApplication.spouseLastName());
        driver.findElement(spouseFirstNameInput).sendKeys(marriageApplication.spouseFirstName());
        driver.findElement(spouseMiddleNameInput).sendKeys(marriageApplication.spouseMiddleName());
        driver.findElement(spouseBirthDateInput).sendKeys(marriageApplication.spouseBirthDate());
        driver.findElement(spousePassportNumberInput).sendKeys(marriageApplication.spousePassportNumber());
    }
}
