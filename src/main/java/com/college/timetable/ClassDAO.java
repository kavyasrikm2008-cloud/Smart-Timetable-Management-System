
package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClassDAO {
    
    public void addClass(Class c)
    {
        
        String sql = "INSERT INTO classes (class_name,department,semester) VALUES(?,?,?)";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1,c.getClassName());
            ps.setString(2,c.getDepartment());
            ps.setInt(3, c.getSemester());
            
            ps.executeUpdate();
            
            System.out.println("Class added successfully");
            
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
       
    }
    
    public List<Class> getAllClasses()
    {
        List<Class> cl = new ArrayList<>();
        
        String sql = "SELECT *FROM classes";
        
         
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery())
        {
            while(rs.next())
            {
                int id = rs.getInt("class_id");
                String name = rs.getString("class_name");
                String department = rs.getString("department");
                int semester = rs.getInt("semester");
                
                Class c = new Class(id,name,department,semester);
                cl.add(c);
            }   
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return cl;
    }
    
    public void updateClass(int id, String name, String department, int semester)
    {
        String sql = "UPDATE classes SET class_name = ?,department = ?,semester = ? WHERE class_id = ?";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1,name);
            ps.setString(2, department);
            ps.setInt(3, semester);
            ps.setInt(4, id);
            
            int rows = ps.executeUpdate();
            
            if(rows > 0)
            {
                System.out.println("class updated successfully");
            }
            else
            {
                System.out.println("class ID not found");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
    }
            
    public void deleteClass (int id)
    {
        String sql = "DELETE FROM classes WHERE class_id = ?";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, id);
            
            int rows = ps.executeUpdate();
            
            if(rows > 0)
            {
                System.out.println("class deleted successfully");
            }
            else
            {
                System.out.println("class ID not found");
            }
            
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    
    
}

