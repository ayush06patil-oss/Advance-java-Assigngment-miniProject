package com.college.model;
public class Course {
    private int id, duration, totalSeats, availableSeats;
    private String name, instructor;
    public Course() {}
    public Course(int id,String name,String instructor,int duration,int totalSeats,int availableSeats){
        this.id=id;this.name=name;this.instructor=instructor;this.duration=duration;this.totalSeats=totalSeats;this.availableSeats=availableSeats;
    }
    public int getId(){return id;} public void setId(int v){id=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getInstructor(){return instructor;} public void setInstructor(String v){instructor=v;}
    public int getDuration(){return duration;} public void setDuration(int v){duration=v;}
    public int getTotalSeats(){return totalSeats;} public void setTotalSeats(int v){totalSeats=v;}
    public int getAvailableSeats(){return availableSeats;} public void setAvailableSeats(int v){availableSeats=v;}
}
