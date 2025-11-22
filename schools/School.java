package com.ga.schools;

import java.util.ArrayList;
import java.util.List;

public class School {
    String campusName;
    ClassRoom classRoom;
    List<ClassRoom> classRoomList;

    public School() {
        classRoomList = new ArrayList<>();
    }

    public School(String campusName, ClassRoom classRoom, List<ClassRoom> classRoomList) {
        this.campusName = campusName;
        this.classRoom = classRoom;
        this.classRoomList = classRoomList;
    }
}
