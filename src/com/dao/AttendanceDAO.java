package com.dao;


import com.Main;
import com.connection.DBConnection;
import com.service.Validation;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AttendanceDAO {

    Connection con;
    PreparedStatement ps;
    Scanner sc = Main.SCANNER;

    // ==========================================
    // Mark Attendance
    // ==========================================

    public void markAttendance() {

        try {

            con = DBConnection.getConnection();

            int studentId = Main.readInt("Enter Student ID : ");
            int courseId = Main.readInt("Enter Course ID : ");

            // Check Student Exists

            String checkStudent =
                    "SELECT * FROM students WHERE student_id=?";

            ps = con.prepareStatement(checkStudent);

            ps.setInt(1, studentId);

            ResultSet rsStudent = ps.executeQuery();

            if (!rsStudent.next()) {

                System.out.println("Student Not Found.");

                return;

            }

            // Check Course Exists

            String checkCourse =
                    "SELECT * FROM courses WHERE course_id=?";

            ps = con.prepareStatement(checkCourse);

            ps.setInt(1, courseId);

            ResultSet rsCourse = ps.executeQuery();

            if (!rsCourse.next()) {

                System.out.println("Course Not Found.");

                return;

            }

            // Attendance Date

            System.out.print("Enter Attendance Date (yyyy-mm-dd) : ");

            String date = sc.nextLine();

            Date attendanceDate = Date.valueOf(date);

            // Attendance Status

            System.out.print("Enter Status (Present/Absent) : ");

            String status = sc.nextLine();

            if (!Validation.isValidStatus(status)) {

                System.out.println("Invalid Attendance Status.");

                return;

            }

            // Duplicate Attendance Check

            String duplicate =
                    "SELECT * FROM attendance " +
                    "WHERE student_id=? " +
                    "AND course_id=? " +
                    "AND attendance_date=?";

            ps = con.prepareStatement(duplicate);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setDate(3, attendanceDate);

            ResultSet rsDuplicate = ps.executeQuery();

            if (rsDuplicate.next()) {

                System.out.println("Attendance Already Marked.");

                return;

            }

            // Insert Attendance

            String insert =
                    "INSERT INTO attendance(student_id,course_id,attendance_date,status) " +
                    "VALUES(?,?,?,?)";

            ps = con.prepareStatement(insert);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setDate(3, attendanceDate);
            ps.setString(4, status);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("--------------------------------");

                System.out.println("Attendance Marked Successfully.");

                System.out.println("--------------------------------");

            }

            else {

                System.out.println("Attendance Not Marked.");

            }

        }

        catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }
    
    
 // ==========================================
 // View Attendance Report (INNER JOIN)
 // ==========================================

 public void viewAttendance() {

     try {

         con = DBConnection.getConnection();

         String sql =
                 "SELECT " +
                 "a.attendance_id, " +
                 "s.student_name, " +
                 "c.course_name, " +
                 "a.attendance_date, " +
                 "a.status " +
                 "FROM attendance a " +
                 "INNER JOIN students s " +
                 "ON a.student_id = s.student_id " +
                 "INNER JOIN courses c " +
                 "ON a.course_id = c.course_id " +
                 "ORDER BY a.attendance_date";

         ps = con.prepareStatement(sql);

         ResultSet rs = ps.executeQuery();

         System.out.println("\n====================================================================================================");

         System.out.printf("%-8s %-20s %-25s %-15s %-10s%n",
                 "Att ID",
                 "Student Name",
                 "Course Name",
                 "Date",
                 "Status");

         System.out.println("====================================================================================================");

         boolean found = false;

         while (rs.next()) {

             found = true;

             System.out.printf("%-8d %-20s %-25s %-15s %-10s%n",

                     rs.getInt("attendance_id"),

                     rs.getString("student_name"),

                     rs.getString("course_name"),

                     rs.getDate("attendance_date"),

                     rs.getString("status"));

         }

         if (!found) {

             System.out.println("No Attendance Records Found.");

         }

         System.out.println("====================================================================================================");

     }

     catch (Exception e) {

         System.out.println("Error : " + e.getMessage());

     }

 }
 
//==========================================
//Update Attendance
//==========================================

public void updateAttendance() {

  try {

      con = DBConnection.getConnection();

      int attendanceId = Main.readInt("Enter Attendance ID : ");

      // Check Attendance Exists

      String check =
              "SELECT * FROM attendance WHERE attendance_id=?";

      ps = con.prepareStatement(check);

      ps.setInt(1, attendanceId);

      ResultSet rs = ps.executeQuery();

      if (!rs.next()) {

          System.out.println("Attendance Record Not Found.");

          return;

      }

      // Attendance Date

      System.out.print("Enter New Attendance Date (yyyy-mm-dd) : ");

      String date = sc.nextLine();

      Date attendanceDate = Date.valueOf(date);

      // Attendance Status

      System.out.print("Enter Status (Present/Absent) : ");

      String status = sc.nextLine();

      if (!Validation.isValidStatus(status)) {

          System.out.println("Invalid Attendance Status.");

          return;

      }

      // Update Query

      String update =
              "UPDATE attendance SET attendance_date=?, status=? WHERE attendance_id=?";

      ps = con.prepareStatement(update);

      ps.setDate(1, attendanceDate);

      ps.setString(2, status);

      ps.setInt(3, attendanceId);

      int rows = ps.executeUpdate();

      if (rows > 0) {

          System.out.println("--------------------------------");

          System.out.println("Attendance Updated Successfully.");

          System.out.println("--------------------------------");

      } else {

          System.out.println("Attendance Update Failed.");

      }

  }

  catch (Exception e) {

      System.out.println("Error : " + e.getMessage());

  }

}

//=========================================
//Delete Attendance
//=========================================

public void deleteAttendance() {

 try {

     con = DBConnection.getConnection();

     int attendanceId = Main.readInt("Enter Attendance ID : ");

     String check =
             "SELECT * FROM attendance WHERE attendance_id=?";

     ps = con.prepareStatement(check);

     ps.setInt(1, attendanceId);

     ResultSet rs = ps.executeQuery();

     if (!rs.next()) {

         System.out.println("Attendance Record Not Found.");

         return;

     }

     System.out.print("Are you sure? (yes/no) : ");

     String choice = sc.nextLine();

     if (!choice.equalsIgnoreCase("yes")) {

         System.out.println("Delete Cancelled.");

         return;

     }

     String delete =
             "DELETE FROM attendance WHERE attendance_id=?";

     ps = con.prepareStatement(delete);

     ps.setInt(1, attendanceId);

     int rows = ps.executeUpdate();

     if (rows > 0) {

         System.out.println("--------------------------------");

         System.out.println("Attendance Deleted Successfully.");

         System.out.println("--------------------------------");

     }

     else {

         System.out.println("Delete Failed.");

     }

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}

//=========================================
//Attendance Count
//=========================================

public void attendanceCount() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT COUNT(*) AS total FROM attendance";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     if (rs.next()) {

         System.out.println("--------------------------------");

         System.out.println("Total Attendance Records : "
                 + rs.getInt("total"));

         System.out.println("--------------------------------");

     }

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}



//=========================================
//Attendance Percentage Report
//=========================================

public void attendancePercentage() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT " +
             "s.student_id, " +
             "s.student_name, " +
             "COUNT(a.attendance_id) AS total_classes, " +
             "SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) AS present_count, " +
             "ROUND((SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) * 100.0 / COUNT(a.attendance_id)),2) AS attendance_percentage " +
             "FROM students s " +
             "INNER JOIN attendance a " +
             "ON s.student_id = a.student_id " +
             "GROUP BY s.student_id, s.student_name";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     System.out.println("\n==============================================================================================");

     System.out.printf("%-5s %-20s %-15s %-15s %-15s%n",
             "ID",
             "Student Name",
             "Classes",
             "Present",
             "Percentage");

     System.out.println("==============================================================================================");

     while (rs.next()) {

         System.out.printf("%-5d %-20s %-15d %-15d %-15.2f%n",

                 rs.getInt("student_id"),

                 rs.getString("student_name"),

                 rs.getInt("total_classes"),

                 rs.getInt("present_count"),

                 rs.getDouble("attendance_percentage"));

     }

     System.out.println("==============================================================================================");

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}










 
 

}