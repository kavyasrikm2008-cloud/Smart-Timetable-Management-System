
package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {
    
    public void addRoom(Room room)
    {
        String sql = "INSERT INTO rooms (room_name,capacity,room_type) VALUES(?,?,?)";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, room.getRoomName());
            ps.setInt(2,room.getCapacity());
            ps.setString(3, room.getRoomType());
            
            ps.executeUpdate();
            
            System.out.println("Room added successfully");
            
            
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
    }
    
    public List<Room> getAllRooms()
    {
        List<Room> rooms = new ArrayList<>();
        
        String sql = "SELECT *FROM rooms";
        
         try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery())
         {
             while(rs.next())
             {
                 int id = rs.getInt("room_id");
                 String name = rs.getString("room_name");
                 int capacity = rs.getInt("capacity");
                 String type = rs.getString("room_type");
                 
                 Room room = new Room(id,name,capacity,type);
                 
                 rooms.add(room);
             }
         }
         
         catch(SQLException e)
         {
            e.printStackTrace(); 
         }
         return rooms;
        
    }
            
  public void updateRoom(int id,String name,int capacity,String type)
  {
      String sql = "UPDATE rooms SET room_name = ?, capacity = ?, room_type = ? WHERE room_id = ? ";
      
       try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
       {
           ps.setString(1,name);
           ps.setInt(2, capacity);
           ps.setString(3,type);
           ps.setInt(4,id);
           
           int rows = ps.executeUpdate();
           
           if(rows > 0)
           {
               System.out.println("Room updated successfully");
           }
           else
           {
               System.out.println("Room ID not found");
           }
       }
       catch(SQLException e)
       {
           e.printStackTrace();
       }
  }
  
  public void deleteRoom(int id)
  {
      String sql = "DELETE FROM rooms WHERE room_id = ?";
      
       try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
       {
           ps.setInt(1, id);
           
          int rows =  ps.executeUpdate();
          
          if(rows > 0)
           {
               System.out.println("Room deleted successfully");
           }
           else
           {
               System.out.println("Room ID not found");
           }
           
         
       }
       
       catch(SQLException e)
       {
           e.printStackTrace();
       }
  }
    
}
