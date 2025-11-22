package com.ga.schools;

public class Demo {
    public Demo(){

    }

    public static void main(String[] args) {
        School school = new School();
        school.campusName = "IT Campus";

        Teacher Saad = new Teacher("Saad", "Iqbal");
        ClassRoom room = new ClassRoom("Room 404", Saad);

        Student s1 = new Student("Khalil", "Hasan", "3.0");
        Student s2 = new Student("Ali", "Mohd", "2.0",2.0);
        room.studentList.add(s1);
        room.studentList.add(s2);
        school.classRoomList.add(room);

        System.out.println(room.toString());
        System.out.println(s1.toString());
        System.out.println(s2.toString());

    }
}
