package dev.tests.tests;

import dev.tests.base.BaseTest;
import dev.tests.pages.BirthDataPage;
import dev.tests.pages.MainPage;
import dev.tests.pages.RegistrationPage;
import dev.tests.testvalues.TestValues;
import dev.tests.utils.DateUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class BirthTest extends BaseTest {

    @Test
    public void registerBirth() {
        MainPage mainPage = new MainPage();
        RegistrationPage registrationPage = new RegistrationPage();
        BirthDataPage birthDataPage = new BirthDataPage();

        mainPage.loginAsUser();
        registrationPage.fillApplicantData(TestValues.TEST_APPLICANT);
        registrationPage.clickNext();

        registrationPage.selectBirth();
        registrationPage.fillCitizenData(TestValues.TEST_CITIZEN);
        registrationPage.clickNext();

        birthDataPage.fillBirthData(TestValues.TEST_BIRTH);
        registrationPage.submitApplication();

        Assertions.assertTrue(registrationPage.isSuccessMessageDisplayed(), "Сообщение об успешной регистрации не отображается");

        Assertions.assertTrue(registrationPage.getApplicationNumber().matches("[0-9]+"), "Номер заявки не отображается");

        Assertions.assertDoesNotThrow(
                () -> LocalDate.parse(registrationPage.getRegistrationDate(), DateUtil.REGISTRATION_DATE_FORMAT));

        Assertions.assertEquals("На рассмотрении.", registrationPage.getApplicationStatus(), "Некорректный статус заявки");

        Assertions.assertTrue(registrationPage.isRefreshButtonDisplayed(), "Кнопка «Обновить» не отображается");
        Assertions.assertTrue(registrationPage.isCreateNewApplicationButtonDisplayed(), "Кнопка «Создать новую заявку» не отображается");
        Assertions.assertTrue(registrationPage.isCloseButtonDisplayed(), "Кнопка «Закрыть» не отображается");
    }
}
