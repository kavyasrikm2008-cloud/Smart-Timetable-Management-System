package com.college.timetable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class TimeTableViewDAO {

   public void displayTimeTable(DefaultTableModel model) {

    String sql = "SELECT "
            + "timetable.timetable_id, "
            + "classes.class_name, "
            + "subjects.subject_name, "
            + "teachers.name, "
            + "rooms.room_name, "
            + "time_slots.day_of_week, "
            + "time_slots.period_no, "
            + "time_slots.start_time, "
            + "time_slots.end_time "
            + "FROM timetable "
            + "INNER JOIN classes ON timetable.class_id = classes.class_id "
            + "INNER JOIN subjects ON timetable.subject_id = subjects.subject_id "
            + "INNER JOIN teachers ON timetable.teacher_id = teachers.teacher_id "
            + "INNER JOIN rooms ON timetable.room_id = rooms.room_id "
            + "INNER JOIN time_slots ON timetable.slot_id = time_slots.slot_id "
            + "ORDER BY timetable.timetable_id ASC";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        model.setRowCount(0);

        while (rs.next()) {

            Object[] row = {
                rs.getInt("timetable_id"),
                rs.getString("class_name"),
                rs.getString("subject_name"),
                rs.getString("name"),
                rs.getString("room_name"),
                rs.getString("day_of_week"),
                rs.getInt("period_no"),
                rs.getTime("start_time"),
                rs.getTime("end_time")
            };
           
            model.addRow(row);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
   
   public void displayClassTimetable(DefaultTableModel model, int classId) {

    String sql = "SELECT "
            + "time_slots.day_of_week, "
            + "time_slots.period_no, "
            + "time_slots.start_time, "
            + "time_slots.end_time, "
            + "subjects.subject_name, "
            + "teachers.name, "
            + "rooms.room_name "
            + "FROM timetable "
            + "INNER JOIN subjects ON timetable.subject_id = subjects.subject_id "
            + "INNER JOIN teachers ON timetable.teacher_id = teachers.teacher_id "
            + "INNER JOIN rooms ON timetable.room_id = rooms.room_id "
            + "INNER JOIN time_slots ON timetable.slot_id = time_slots.slot_id "
            + "WHERE timetable.class_id = ? "
            + "ORDER BY time_slots.day_of_week, time_slots.period_no";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, classId);

        try (ResultSet rs = ps.executeQuery()) {

            model.setRowCount(0);

            while (rs.next()) {

                Object[] row = {
                    rs.getString("day_of_week"),
                    rs.getInt("period_no"),
                    rs.getTime("start_time"),
                    rs.getTime("end_time"),
                    rs.getString("subject_name"),
                    rs.getString("name"),
                    rs.getString("room_name")
                };

                model.addRow(row);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
   
   public void displayDashboardTimetable(DefaultTableModel model) {

    String sql = "SELECT "
            + "time_slots.day_of_week, "
            + "time_slots.period_no, "
            + "subjects.subject_name, "
            + "teachers.name, "
            + "rooms.room_name "
            + "FROM timetable "
            + "INNER JOIN subjects ON timetable.subject_id = subjects.subject_id "
            + "INNER JOIN teachers ON timetable.teacher_id = teachers.teacher_id "
            + "INNER JOIN rooms ON timetable.room_id = rooms.room_id "
            + "INNER JOIN time_slots ON timetable.slot_id = time_slots.slot_id "
            + "ORDER BY FIELD(time_slots.day_of_week, "
            + "'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday'), "
            + "time_slots.period_no";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        model.setRowCount(0);

        while (rs.next()) {

            Object[] row = {
                rs.getString("day_of_week"),
                rs.getInt("period_no"),
                rs.getString("subject_name"),
                rs.getString("name"),
                rs.getString("room_name")
            };

            model.addRow(row);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
