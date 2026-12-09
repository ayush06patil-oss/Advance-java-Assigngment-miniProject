package com.college.model;

public class RegistrationReport {
    private String courseName;
    private int registeredCount;
    private int availableSeats;

    public RegistrationReport(String courseName, int registeredCount, int availableSeats) {
        this.courseName = courseName;
        this.registeredCount = registeredCount;
        this.availableSeats = availableSeats;
    }

    public RegistrationReport(String courseName, long registeredCount, int availableSeats) {
        this(courseName, (int) registeredCount, availableSeats);
    }

    public String getCourseName() { return courseName; }
    public int getRegisteredCount() { return registeredCount; }
    public int getAvailableSeats() { return availableSeats; }
}
