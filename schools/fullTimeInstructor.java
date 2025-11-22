package com.ga.schools;

public class fullTimeInstructor extends Teacher{
    double salaryRate;
    public fullTimeInstructor(String firstName, String lastName) {
        super(firstName, lastName);
        this.salaryRate = 9999;
    }
}
