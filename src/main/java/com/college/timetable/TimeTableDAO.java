
package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TimeTableDAO {
    
    public void addTimeTable(TimeTable table)
    {
        String sql = "INSERT INTO timetable (class_id,subject_id,teacher_id,room_id,slot_id) VALUES(?,?,?,?,?) ";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
         {
             ps.setInt(1, table.getClassID());
             ps.setInt(2, table.getSubjectID());
             ps.setInt(3, table.getTeacherID());
             ps.setInt(4, table.getRoomID());
             ps.setInt(5, table.getSlotID());
             
             ps.executeUpdate();
             
             System.out.println("TimeTable added successfully");
             
         }
         
         catch(SQLException e)
         {
            e.printStackTrace(); 
         }
    }
    
    public List<TimeTable> getAllTimeTable()
    {
        List<TimeTable> tables = new ArrayList<>();
        
        String sql = "SELECT *FROM timetable";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery())
         {
             while(rs.next())
             {
                 int id = rs.getInt("timetable_id");
                 int classId = rs.getInt("class_id");
                 int subjectId = rs.getInt("subject_id");
                 int teacherId = rs.getInt("teacher_id");
                 int roomId = rs.getInt("room_id");
                 int slotId = rs.getInt("slot_id");
                 
                 TimeTable table = new TimeTable(id,classId,subjectId,teacherId,roomId,slotId);
                 
                 tables.add(table);
                 
             }
         }
         catch(SQLException e)
         {
             e.printStackTrace();
         }
         
         return tables;
    }
    
    public void updateTimeTable(int id,int classId,int subjectId,int teacherId,int roomId,int slotId)
    {
      String sql = "UPDATE timetable SET class_id = ?, subject_id = ?, teacher_id = ?, room_id = ?, slot_id = ? WHERE timetable_id = ?";
      
       try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
       {
           ps.setInt(1,classId);
           ps.setInt(2, subjectId);
           ps.setInt(3, teacherId);
           ps.setInt(4, roomId);
           ps.setInt(5, slotId);
           ps.setInt(6, id);
           int rows = ps.executeUpdate();
           
           if(rows > 0)
           {
               System.out.println("TimeTable updated successfully");
           }
           else
           {
               System.out.println("TimeTable ID not found");
           }
                   
       }
       
       catch(SQLException e)
       {
           e.printStackTrace();
       }
           
    }
    
    public void deleteTimeTable(int id)
    {
        String sql = "DELETE FROM timetable WHERE timetable_id = ?";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
         {
             ps.setInt(1, id);
             
              
           int rows = ps.executeUpdate();
           
           if(rows > 0)
           {
               System.out.println("TimeTable deleted successfully");
           }
           else
           {
               System.out.println("TimeTable ID not found");
           }
                   
       }
       
       catch(SQLException e)
       {
           e.printStackTrace();
       }
         
    }
    
public boolean hasTeacherConflict(int teacherId, int slotId) throws SQLException
{
    String sql = "SELECT * FROM timetable "
               + "WHERE teacher_id = ? AND slot_id = ?";

    try(Connection con = DatabaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, teacherId);
        ps.setInt(2, slotId);

        try(ResultSet rs = ps.executeQuery()) {
            return rs.next();
        }
    }
}



public boolean hasRoomConflict(int roomId, int slotId) throws SQLException
{
    String sql = "SELECT * FROM timetable "
               + "WHERE room_id = ? AND slot_id = ?";

    try(Connection con = DatabaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, roomId);
        ps.setInt(2, slotId);

        try(ResultSet rs = ps.executeQuery()) {
            return rs.next();
        }
    }
}

public boolean hasClassConflict(int classId, int slotId) throws SQLException
{
    String sql = "SELECT * FROM timetable "
               + "WHERE class_id = ? AND slot_id = ?";

    try(Connection con = DatabaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, classId);
        ps.setInt(2, slotId);

        try(ResultSet rs = ps.executeQuery()) {
            return rs.next();
        }
    }
}
    
}
