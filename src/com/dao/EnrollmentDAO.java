package com.dao;



import com.Main;
import com.connection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EnrollmentDAO {

    Connection con;
    PreparedStatement ps;
    Scanner sc = Main.SCANNER;

    //=========================================
    // Enroll Student (Transaction)
    //=========================================

    public void enrollStudent() {

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            int studentId = Main.readInt("Enter Student ID : ");

            int courseId = Main.readInt("Enter Course ID : ");

            // ----------------------------
            // Check Student Exists
            // ----------------------------

            String checkStudent =
                    "SELECT * FROM students WHERE student_id=?";

            ps = con.prepareStatement(checkStudent);

            ps.setInt(1, studentId);

            ResultSet rsStudent = ps.executeQuery();

            if (!rsStudent.next()) {

                System.out.println("Student Not Found.");

                con.rollback();

                return;

            }

            // ----------------------------
            // Check Course Exists
            // ----------------------------

            String checkCourse =
                    "SELECT * FROM courses WHERE course_id=?";

            ps = con.prepareStatement(checkCourse);

            ps.setInt(1, courseId);

            ResultSet rsCourse = ps.executeQuery();

            if (!rsCourse.next()) {

                System.out.println("Course Not Found.");

                con.rollback();

                return;

            }

            // ----------------------------
            // Check Duplicate Enrollment
            // ----------------------------

            String duplicate =
                    "SELECT * FROM enrollments WHERE student_id=? AND course_id=?";

            ps = con.prepareStatement(duplicate);

            ps.setInt(1, studentId);

            ps.setInt(2, courseId);

            ResultSet rsDuplicate = ps.executeQuery();

            if (rsDuplicate.next()) {

                System.out.println("Student Already Enrolled.");

                con.rollback();

                return;

            }

            // ----------------------------
            // Insert Enrollment
            // ----------------------------

            String insert =
                    "INSERT INTO enrollments(student_id,course_id) VALUES(?,?)";

            ps = con.prepareStatement(insert);

            ps.setInt(1, studentId);

            ps.setInt(2, courseId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                con.commit();

                System.out.println("--------------------------------");

                System.out.println("Enrollment Successful.");

                System.out.println("--------------------------------");

            } else {

                con.rollback();

                System.out.println("Enrollment Failed.");

            }

            con.setAutoCommit(true);

        }

        catch (Exception e) {

            try {

                if (con != null) {

                    con.rollback();

                }

            }

            catch (Exception ex) {

                ex.printStackTrace();

            }

            System.out.println("Transaction Failed.");

            System.out.println(e.getMessage());

        }

    }
    
    
  //=========================================
 // View Enrollments (INNER JOIN)
 //=========================================

 public void viewEnrollments() {

     try {

         con = DBConnection.getConnection();

         String sql =
                 "SELECT e.enrollment_id, " +
                 "s.student_name, " +
                 "c.course_name, " +
                 "e.enrollment_date " +
                 "FROM enrollments e " +
                 "INNER JOIN students s " +
                 "ON e.student_id = s.student_id " +
                 "INNER JOIN courses c " +
                 "ON e.course_id = c.course_id " +
                 "ORDER BY e.enrollment_id";

         ps = con.prepareStatement(sql);

         ResultSet rs = ps.executeQuery();

         System.out.println("\n==========================================================================================");

         System.out.printf("%-10s %-25s %-30s %-15s%n",
                 "Enroll ID",
                 "Student Name",
                 "Course Name",
                 "Enroll Date");

         System.out.println("==========================================================================================");

         boolean found = false;

         while (rs.next()) {

             found = true;

             System.out.printf("%-10d %-25s %-30s %-15s%n",

                     rs.getInt("enrollment_id"),

                     rs.getString("student_name"),

                     rs.getString("course_name"),

                     rs.getDate("enrollment_date"));

         }

         if (!found) {

             System.out.println("No Enrollment Records Found.");

         }

         System.out.println("==========================================================================================");

     }

     catch (Exception e) {

         System.out.println("Error : " + e.getMessage());

     }

 }
 
//=========================================
//Delete Enrollment
//=========================================

public void deleteEnrollment() {

  try {

      con = DBConnection.getConnection();

      int enrollmentId = Main.readInt("Enter Enrollment ID : ");

      // Check Enrollment Exists

      String check =
              "SELECT * FROM enrollments WHERE enrollment_id=?";

      ps = con.prepareStatement(check);

      ps.setInt(1, enrollmentId);

      ResultSet rs = ps.executeQuery();

      if (!rs.next()) {

          System.out.println("Enrollment Not Found.");

          return;

      }

      System.out.print("Are you sure? (yes/no) : ");

      String choice = sc.nextLine();

      if (!choice.equalsIgnoreCase("yes")) {

          System.out.println("Delete Cancelled.");

          return;

      }

      String delete =
              "DELETE FROM enrollments WHERE enrollment_id=?";

      ps = con.prepareStatement(delete);

      ps.setInt(1, enrollmentId);

      int rows = ps.executeUpdate();

      if (rows > 0) {

          System.out.println("--------------------------------");

          System.out.println("Enrollment Deleted Successfully.");

          System.out.println("--------------------------------");

      } else {

          System.out.println("Delete Failed.");

      }

  }

  catch (Exception e) {

      System.out.println("Error : " + e.getMessage());

  }

}

//=========================================
//Total Enrollments
//=========================================

public void enrollmentCount() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT COUNT(*) AS total FROM enrollments";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     if (rs.next()) {

         System.out.println("--------------------------------");

         System.out.println("Total Enrollments : "
                 + rs.getInt("total"));

         System.out.println("--------------------------------");

     }

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}


//=========================================
//Search Enrollment By Student ID
//=========================================

public void searchEnrollmentByStudentId() {

 try {

     con = DBConnection.getConnection();

     int studentId = Main.readInt("Enter Student ID : ");

     String sql =
             "SELECT e.enrollment_id, " +
             "s.student_name, " +
             "c.course_name, " +
             "e.enrollment_date " +
             "FROM enrollments e " +
             "INNER JOIN students s " +
             "ON e.student_id=s.student_id " +
             "INNER JOIN courses c " +
             "ON e.course_id=c.course_id " +
             "WHERE s.student_id=?";

     ps = con.prepareStatement(sql);

     ps.setInt(1, studentId);

     ResultSet rs = ps.executeQuery();

     boolean found = false;

     System.out.println();

     while (rs.next()) {

         found = true;

         System.out.println("--------------------------------");

         System.out.println("Enrollment ID : "
                 + rs.getInt("enrollment_id"));

         System.out.println("Student Name  : "
                 + rs.getString("student_name"));

         System.out.println("Course Name   : "
                 + rs.getString("course_name"));

         System.out.println("Enroll Date   : "
                 + rs.getDate("enrollment_date"));

     }

     if (!found) {

         System.out.println("No Enrollment Found.");

     }

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}






 
 

}