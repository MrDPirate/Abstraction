package com.ga.schools;

public class Student extends Person implements StudentRole{
    double currentGrade;

    public Student(String firstName, String lastName, String currentGrade) {
        super(firstName, lastName);
        this.currentGrade = Double.parseDouble(currentGrade);
    }

    public Student(String firstName, String lastName, String currentGrade, double gradeValue) {
        super(firstName, lastName);
        this.currentGrade = gradeValue;
    }

    @Override
    public String toString() {
        return "Student: " + firstName + " " + lastName + ", Grade: " + currentGrade;
    }

    @Override
    public void Learn() {
        System.out.println(firstName + " is learning");
    }
}
