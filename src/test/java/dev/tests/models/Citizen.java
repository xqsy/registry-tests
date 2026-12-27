package dev.tests.models;

public record Citizen(
        String lastName,
        String firstName,
        String middleName,
        String birthDate,
        String passportNumber,
        String sex,
        String registrationAddress
) {
}
