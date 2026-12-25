package dev.tests.pages;

import dev.tests.base.BasePage;
import dev.tests.models.Admin;
import dev.tests.models.Applicant;
import dev.tests.models.Citizen;
import org.openqa.selenium.By;

public class RegistrationPage extends BasePage {

    private final By lastNameInput = By.xpath("//input[@id=//label[text()='Фамилия']/@for]");
    private final By firstNameInput = By.xpath("//input[@id=//label[text()='Имя']/@for]");
    private final By middleNameInput = By.xpath("//input[@id=//label[text()='Отчество']/@for]");
    private final By phoneNumberInput = By.xpath("//input[@id=//label[text()='Телефон']/@for]");
    private final By passportNumberInput = By.xpath("//input[@id=//label[text()='Номер паспорта']/@for]");
    private final By registrationAddressInput = By.xpath("//input[@id=//label[text()='Адрес прописки']/@for]");
    private final By birthDateInput = By.xpath("//input[@id=//label[text()='Дата рождения']/@for]");
    private final By sexInput = By.xpath("//input[@id=//label[text()='Пол']/@for]");

    private final By nextButton = By.xpath("//button[text()='Далее']");

    private final By marriageButton = By.xpath("//button[text()='Регистрация брака']");
    private final By birthButton = By.xpath("//button[text()='Регистрация рождения']");
    private final By deathButton = By.xpath("//button[text()='Регистрация смерти']");

    private final By endButton = By.xpath("//button[text()='Завершить']");

    private final By successMessage = By.xpath("//span[text()='Спасибо за обращение!']");
    private final By applicationNumber = By.xpath("//span[contains(text(), 'Ваша заявка №')]");
    private final By registrationDate = By.xpath("//span[contains(text(), 'Дата регистрации заявки')]");
    private final By applicationStatus = By.xpath("//span[contains(text(), 'Статус заявки:')]");

    private final By refreshButton = By.xpath("//button[text()='Обновить']");
    private final By createNewButton = By.xpath("//button[text()='Создать новую заявку']");
    private final By closeButton = By.xpath("//button[text()='Закрыть']");

    public void fillAdminData(Admin admin) {

        driver.findElement(lastNameInput).sendKeys(admin.lastName());
        driver.findElement(firstNameInput).sendKeys(admin.firstName());
        driver.findElement(middleNameInput).sendKeys(admin.middleName());
        driver.findElement(phoneNumberInput).sendKeys(admin.phoneNumber());
        driver.findElement(passportNumberInput).sendKeys(admin.passportNumber());
        driver.findElement(birthDateInput).sendKeys(admin.birthDate());

    }

    public void fillApplicantData(Applicant applicant) {

        driver.findElement(lastNameInput).sendKeys(applicant.lastName());
        driver.findElement(firstNameInput).sendKeys(applicant.firstName());
        driver.findElement(middleNameInput).sendKeys(applicant.middleName());
        driver.findElement(phoneNumberInput).sendKeys(applicant.phoneNumber());
        driver.findElement(passportNumberInput).sendKeys(applicant.passportNumber());
        driver.findElement(registrationAddressInput).sendKeys(applicant.registrationAddress());

    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    public void selectMarriage() {
        driver.findElement(marriageButton).click();
    }

    public void selectBirth() {
        driver.findElement(birthButton).click();
    }

    public void selectDeath() {
        driver.findElement(deathButton).click();
    }

    public void fillCitizenData(Citizen citizen) {

        driver.findElement(lastNameInput).sendKeys(citizen.lastName());
        driver.findElement(firstNameInput).sendKeys(citizen.firstName());
        driver.findElement(middleNameInput).sendKeys(citizen.middleName());
        driver.findElement(birthDateInput).sendKeys(citizen.birthDate());
        driver.findElement(passportNumberInput).sendKeys(citizen.passportNumber());
        driver.findElement(sexInput).sendKeys(citizen.sex());
        driver.findElement(registrationAddressInput).sendKeys(citizen.registrationAddress());
    }

    public void submitApplication() {
        driver.findElement(endButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public String getApplicationNumber() {
        String text = driver.findElement(applicationNumber).getText();
        return text.split(" ")[3];
    }

    public String getRegistrationDate() {
        String text = driver.findElement(registrationDate).getText();
        return text.replace("Дата регистрации заявки ", "");
    }

    public String getApplicationStatus() {
        String text = driver.findElement(applicationStatus).getText();
        return text.replace("Статус заявки: ", "");
    }

    public boolean isRefreshButtonDisplayed() {
        return driver.findElement(refreshButton).isDisplayed();
    }

    public boolean isCreateNewApplicationButtonDisplayed() {
        return driver.findElement(createNewButton).isDisplayed();
    }

    public boolean isCloseButtonDisplayed() {
        return driver.findElement(closeButton).isDisplayed();
    }
}
