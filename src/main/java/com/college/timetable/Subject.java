
package com.college.timetable;

public class Subject {
    
    private int subjectID;
    private String SubjectName;
    private String department;
    private int semester;
    private int hoursperweek;
    private String type;

    public Subject(int subjectID, String SubjectName, String department, int semester, int hoursperweek, String type) {
        this.subjectID = subjectID;
        this.SubjectName = SubjectName;
        this.department = department;
        this.semester = semester;
        this.hoursperweek = hoursperweek;
        this.type = type;
    }

    public int getSubjectID() {
        return subjectID;
    }

    public String getSubjectName() {
        return SubjectName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public int getHoursperweek() {
        return hoursperweek;
    }

    public String getType() {
        return type;
    }
    
    
}
