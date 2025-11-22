package com.ga.schools;

import java.util.ArrayList;
import java.util.List;

public class ClassRoom {
    String className;
    Teacher teacher;
    List<Student> studentList;

    public ClassRoom(String name, Teacher teacher) {
        this.className = name;
        this.teacher = teacher;
        this.studentList = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "ClassRoom: " + className +
                "\nTeacher: " + teacher +
                "\nStudents: " + studentList;
    }


}
