
package com.college.timetable;

public class Teacher {
    
    private int teacherID;
    private String name;
    private String email;

    public Teacher(int teacherID, String name, String email) {
        this.teacherID = teacherID;
        this.name = name;
        this.email = email;
    }

    public int getTeacherID() {
        return teacherID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
    
    
}
