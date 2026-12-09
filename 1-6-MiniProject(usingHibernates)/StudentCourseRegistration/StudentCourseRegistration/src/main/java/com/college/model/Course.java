package com.college.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "instructor", nullable = false, length = 100)
    private String instructor;

    @Column(name = "duration", nullable = false)
    private int duration;

    @Column(name = "total_seats", nullable = false)
    private int totalSeats;

    @Column(name = "available_seats", nullable = false)
    private int availableSeats;

    public Course() {}

    public Course(int id, String name, String instructor, int duration, int totalSeats, int availableSeats) {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
        this.duration = duration;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    public int getId() { return id; }
    public void setId(int v) { id = v; }
    public String getName() { return name; }
    public void setName(String v) { name = v; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String v) { instructor = v; }
    public int getDuration() { return duration; }
    public void setDuration(int v) { duration = v; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int v) { totalSeats = v; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int v) { availableSeats = v; }
}
