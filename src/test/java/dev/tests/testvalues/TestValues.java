package dev.tests.testvalues;

import dev.tests.models.Admin;
import dev.tests.models.Applicant;
import dev.tests.models.BirthApplication;
import dev.tests.models.Citizen;
import dev.tests.models.DeathApplication;
import dev.tests.models.MarriageApplication;

public class TestValues {
    public static final Applicant TEST_APPLICANT =
            new Applicant("Новак", "Анна", "Ивановна", "1234567", "МР123456", "Минск, Садовая");

    public static final Citizen TEST_CITIZEN =
            new Citizen("Новак", "Анна", "Ивановна", "15051990", "МР123456", "Жен", "Минск, Садовая");

    public static final MarriageApplication TEST_MARRIAGE =
            new MarriageApplication("01112026", "Петрова", "Петров", "Иван", "Сергеевич", "04041988", "МР111111");

    public static final BirthApplication TEST_BIRTH =
            new BirthApplication("Минск", "Анна Новак", "Иван Петров", "Нина Новак", "Александр Новак");

    public static final DeathApplication TEST_DEATH =
            new DeathApplication("01112026", "Минск, Лесная");

    public static final Admin TEST_ADMIN =
            new Admin("Новак", "Анна", "Ивановна", "1234567", "МР123456", "15051990");
}
