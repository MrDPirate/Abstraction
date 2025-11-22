package com.ga.schools;

public class Teacher extends Person implements TeacherRole {
    double salaryRate;

    public Teacher(String firstName, String lastName) {
        super(firstName, lastName);
        salaryRate=0;
    }

    @Override
    public String toString() {
        return "Teacher: " + firstName + " " + lastName + ", Salary Rate: " + salaryRate;
    }

    @Override
    public void Teach(String role) {
        System.out.println(firstName + " is " + role);
    }
}
