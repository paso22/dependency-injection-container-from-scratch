package ge.paso22.domain;

public record Student(
    long id, String firstName, String lastName, double gpa, int grade, String faculty) {}
