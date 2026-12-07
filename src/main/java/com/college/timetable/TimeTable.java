
package com.college.timetable;


public class TimeTable {
    
    private int timetableID;
    private int classID;
    private int subjectID;
    private int teacherID;
    private int roomID;
    private int slotID;

    public TimeTable(int timetableID, int classID, int subjectID, int teacherID, int roomID, int slotID) {
        this.timetableID = timetableID;
        this.classID = classID;
        this.subjectID = subjectID;
        this.teacherID = teacherID;
        this.roomID = roomID;
        this.slotID = slotID;
    }

    public int getTimetableID() {
        return timetableID;
    }

    public int getClassID() {
        return classID;
    }

    public int getSubjectID() {
        return subjectID;
    }

    public int getTeacherID() {
        return teacherID;
    }

    public int getRoomID() {
        return roomID;
    }

    public int getSlotID() {
        return slotID;
    }
    
    
    
}
