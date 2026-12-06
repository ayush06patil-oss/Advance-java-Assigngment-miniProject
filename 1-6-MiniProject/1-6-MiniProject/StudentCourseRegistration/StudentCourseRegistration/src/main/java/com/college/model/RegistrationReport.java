package com.college.model;
public class RegistrationReport {
    private String courseName; private int registeredCount, availableSeats;
    public RegistrationReport(String courseName,int registeredCount,int availableSeats){this.courseName=courseName;this.registeredCount=registeredCount;this.availableSeats=availableSeats;}
    public String getCourseName(){return courseName;} public int getRegisteredCount(){return registeredCount;}
    public int getAvailableSeats(){return availableSeats;}
}
