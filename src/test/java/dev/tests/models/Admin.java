package dev.tests.models;

public record Admin(
        String lastName,
        String firstName,
        String middleName,
        String phoneNumber,
        String passportNumber,
        String birthDate
) {
}
