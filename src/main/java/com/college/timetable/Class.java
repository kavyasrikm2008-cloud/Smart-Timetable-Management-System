
package com.college.timetable;


public class Class {
    
    private int classID;
    private String className;
    private String department;
    private int semester;

    public Class(int classID, String className, String department, int semester) {
        this.classID = classID;
        this.className = className;
        this.department = department;
        this.semester = semester;
    }

    public int getClassID() {
        return classID;
    }

    public String getClassName() {
        return className;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }
    
    
}
