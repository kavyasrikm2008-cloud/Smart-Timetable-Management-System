
package com.college.timetable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {
    
    public void addTeacher(Teacher teacher)
    {
        String sql = "INSERT INTO teachers(name,email)VALUES(?,?)";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1,teacher.getName());
            ps.setString(2, teacher.getEmail());
            
            ps.executeUpdate();
            System.out.println("Teacher added successfully");
        }
        catch(SQLException e)
        {
            System.out.println("Error adding teacher!");
            e.printStackTrace();
        }
    }
    
    public List<Teacher>getAllTeachers()
    {
        List<Teacher> teachers = new ArrayList<>();
        
        String sql = "SELECT *FROM teachers";
        try(Connection con  =DatabaseConnection.getConnection();
               PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery())
        {
            while(rs.next())
            {
                int id = rs.getInt("teacher_id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                
                Teacher teacher = new Teacher(id,name,email);
                
                teachers.add(teacher);
                
            }
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return teachers;
    
}
    
    public void updateTeacher(int id,String email)
    {
        String sql = "UPDATE teachers SET email = ? WHERE teacher_id = ?";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
           ps.setString(1, email);
           ps.setInt(2, id);
           
           int rows = ps.executeUpdate();
           
           if(rows > 0)
           {
               System.out.println("Teacher updated successfully");
               
           }
           else
           {
               System.out.println("Teacher ID not found");
           }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
            
            
       
    }
    
  public void deleteTeacher(int id)
{
    String sql = "DELETE FROM teachers WHERE teacher_id = ?";

    try(Connection con = DatabaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql))
    {
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if(rows > 0)
        {
            System.out.println("Teacher deleted successfully");
        }
        else
        {
            System.out.println("Teacher ID not found!");
        }
    }
    catch(SQLException e)
    {
        e.printStackTrace();
    }
    
}
}
    
