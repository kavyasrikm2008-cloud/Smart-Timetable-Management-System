
package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {
    
    public void addSubject(Subject subject)
    {
        String sql = "INSERT INTO subjects (subject_name,department,semester,hours_per_week,subject_type) VALUES(?,?,?,?,?)";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, subject.getSubjectName());
            ps.setString(2,subject.getDepartment());
            ps.setInt(3,subject.getSemester());
            ps.setInt(4,subject.getHoursperweek());
            ps.setString(5, subject.getType());
            
            ps.executeUpdate();
            
            System.out.println("Subject added successfully");
            
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    
    public List<Subject> getAllSubjects()
    {
        List<Subject> subjects = new ArrayList<>();
        
        String sql = "SELECT *FROM subjects";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery())
        {
            while(rs.next())
            {
                int id = rs.getInt("subject_id");
                String name = rs.getString("subject_name");
                String department = rs.getString("department");
                int semester = rs.getInt("semester");
                int hours = rs.getInt("hours_per_week");
                String type = rs.getString("subject_type");
                
                Subject subject = new Subject(id,name,department,semester,hours,type);
                
                subjects.add(subject);
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return subjects;
    }
    
    public void updateSubject(int id,String name,String department,int semester,int hours,String type)
    {
        String sql = "UPDATE subjects SET subject_name = ?,department = ?,semester = ?,hours_per_week = ?,subject_type = ? WHERE subject_id = ?";
        
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3,semester);
            ps.setInt(4, hours);
            ps.setString(5,type);
            ps.setInt(6, id);
            
            int rows = ps.executeUpdate();
           
            if(rows > 0)
            {
                System.out.println("Subject updated successfully");
                
            }
            else
            {
                System.out.println("Subject ID not found");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    
    public void deleteSubject(int id)
    {
        String sql = "DELETE FROM subjects WHERE subject_id = ?";
        try(Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, id);
            
            int rows = ps.executeUpdate();
            
            if(rows > 0)
            {
                System.out.println("Subject deleted successfully");
            }
            else
            {
                System.out.println("subject ID not found");
            }
        }
        
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        
    }
            
    
}
