
package com.tcet.model;

public class Student {

    private String name;
    private String roll;
    private int m1;
    private int m2;
    private int m3;

    public Student(String name, String roll, int m1, int m2, int m3) {
        this.name = name;
        this.roll = roll;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public String getName() {
        return name;
    }

    public String getRoll() {
        return roll;
    }

    public int getM1() {
        return m1;
    }

    public int getM2() {
        return m2;
    }

    public int getM3() {
        return m3;
    }

    public int getTotal() {
        return m1 + m2 + m3;
    }

    public double getPercentage() {
        return getTotal() / 3.0;
    }

    public String getResult() {
        return (m1 >= 40 && m2 >= 40 && m3 >= 40) ? "PASS" : "FAIL";
    }

    public void updateMarks(int m1, int m2, int m3) {
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }
}
