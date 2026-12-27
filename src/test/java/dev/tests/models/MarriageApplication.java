package dev.tests.models;

public record MarriageApplication(
        String registrationDate,
        String newLastName,
        String spouseLastName,
        String spouseFirstName,
        String spouseMiddleName,
        String spouseBirthDate,
        String spousePassportNumber
) {
}
