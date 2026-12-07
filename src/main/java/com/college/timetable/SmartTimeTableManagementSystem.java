/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.college.timetable;
import java.sql.Connection;
import java.sql.SQLException;

public class SmartTimeTableManagementSystem {

    public static void main(String[] args) {
       Connection con = DatabaseConnection.getConnection();

if (con != null) {
    System.out.println("Java connected to MySQL successfully!");

    try {
        con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    }
}
