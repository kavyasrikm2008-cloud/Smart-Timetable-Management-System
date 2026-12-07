
package com.college.timetable;

public class Room {
    
    private int roomID;
    private String roomName;
    private int capacity;
    private String roomType;

    public Room(int roomID, String roomName, int capacity, String roomType) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.capacity = capacity;
        this.roomType = roomType;
    }

    public int getRoomID() {
        return roomID;
    }

    public String getRoomName() {
        return roomName;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getRoomType() {
        return roomType;
    }
    
    
}
