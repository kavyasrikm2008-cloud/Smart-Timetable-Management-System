
package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Time;

public class TimeSlotDAO {
    
    public void addTimeSlot(TimeSlot slot)
    {
        String sql = "INSERT INTO time_slots (day_of_week,period_no,start_time,end_time) VALUES(?,?,?,?)";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
         {
             ps.setString(1,slot.getDayOfWeek());
             ps.setInt(2,slot.getPeriodNo());
             ps.setTime(3, slot.getStartTime());
             ps.setTime(4,slot.getEndTime());
             
             ps.executeUpdate();
             
             System.out.println("Time slot added successfully");
         }
         
         catch(SQLException e)
         {
             e.printStackTrace();
         }
    }
    
    public List<TimeSlot> getAllTimeSlots()
    {
        List<TimeSlot> slots = new ArrayList<>();
        
        String sql = "SELECT *FROM time_slots";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery())
         {
             while(rs.next())
             {
                 int id = rs.getInt("slot_id");
                 String day = rs.getString("day_of_week");
                 int period = rs.getInt("period_no");
                 Time start = rs.getTime("start_time");
                 Time end = rs.getTime("end_time");
                 
                 TimeSlot slot = new TimeSlot(id,day,period,start,end);
                 
                 slots.add(slot);
                 
                 
             }
         }
         
         catch(SQLException e)
         {
             e.printStackTrace();
             
         }
         return slots;
    }
    
    public void updateSlot(int id,String day,int period,Time start,Time end)
    {
        String sql = "UPDATE time_slots SET day_of_week = ?, period_no = ?, start_time = ?, end_time = ? WHERE slot_id = ?";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
         {
             ps.setString(1, day);
             ps.setInt(2, period);
             ps.setTime(3, start);
             ps.setTime(4, end);
             ps.setInt(5, id);
             
             int rows = ps.executeUpdate();
             
             if(rows > 0)
             {
                 System.out.println("Time slot updated successfully");
                 
             }
             else
             {
                 System.out.println("Time slot ID not found");
             }
         }
         
         catch(SQLException e)
         {
             e.printStackTrace();
         }
    }
    
    public void deleteTimeSlot(int id)
    {
        String sql = "DELETE FROM time_slots WHERE slot_id = ?";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
         {
             ps.setInt(1,id);
             
             int rows = ps.executeUpdate();
             
             if(rows > 0)
             {
                 System.out.println("Time slot deleted successfully");
                 
             }
             else
             {
                 System.out.println("Time slot ID not found");
             }
         }
         
         catch(SQLException e)
         {
             e.printStackTrace();
         }
         
    }
    
}
