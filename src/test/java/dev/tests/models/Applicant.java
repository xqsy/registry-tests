package dev.tests.models;

public record Applicant(
        String lastName,
        String firstName,
        String middleName,
        String phoneNumber,
        String passportNumber,
        String registrationAddress
) {
}
