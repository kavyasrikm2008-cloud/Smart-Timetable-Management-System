
package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {
    
    private Connection con;
    
    DashboardDAO()
    {
        con = DatabaseConnection.getConnection();
    }
    
    public int getTeacherCount()
    {
        String sql = "SELECT COUNT(*) FROM teachers";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                return rs.getInt(1);
                
                
            }
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return 0;
    }
    
    public int getSubjectCount()
    {
         String sql = "SELECT COUNT(*) FROM subjects";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                return rs.getInt(1);
                
                
            }
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return 0;
    }
    
     public int getClassCount()
    {
         String sql = "SELECT COUNT(*) FROM classes";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                return rs.getInt(1);
                
                
            }
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return 0;
    }
     
      public int getRoomCount()
    {
         String sql = "SELECT COUNT(*) FROM rooms";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                return rs.getInt(1);
                
                
            }
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return 0;
    }
}
