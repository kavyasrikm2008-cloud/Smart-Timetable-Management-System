/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.college.timetable;

import java.sql.Time;

public class TimeSlot {
    
    private int slotID;
    private String dayOfWeek;
    private int periodNo;
    private Time startTime;
    private Time endTime;

    public TimeSlot(int slotID, String dayOfWeek, int periodNo, Time startTime, Time endTime) {
        this.slotID = slotID;
        this.dayOfWeek = dayOfWeek;
        this.periodNo = periodNo;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getSlotID() {
        return slotID;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public int getPeriodNo() {
        return periodNo;
    }

    public Time getStartTime() {
        return startTime;
    }

    public Time getEndTime() {
        return endTime;
    }
    
    
}
