package dev.tests.tests;

import dev.tests.base.BaseTest;
import dev.tests.elements.AdminTable;
import dev.tests.pages.MainPage;
import dev.tests.pages.RegistrationPage;
import dev.tests.testvalues.TestValues;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AdminTest extends BaseTest {

    @Test
    public void applicationStatusCheck() {
        MainPage mainPage = new MainPage();
        RegistrationPage registrationPage = new RegistrationPage();
        AdminTable adminTable = new AdminTable();

        mainPage.loginAsAdmin();
        registrationPage.fillAdminData(TestValues.TEST_ADMIN);
        registrationPage.clickNext();

        adminTable.approveApplication();
        Assertions.assertEquals("Одобрена", adminTable.getApplicationStatus());

        adminTable.rejectApplication();
        Assertions.assertEquals("Отклонена", adminTable.getApplicationStatus());
    }
}
