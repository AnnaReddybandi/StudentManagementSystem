package com.dao;



import com.Main;
import com.connection.DBConnection;
import com.service.Validation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class MarksDAO {

    Connection con;
    PreparedStatement ps;
    Scanner sc = Main.SCANNER;

    //=========================================
    // Add Marks
    //=========================================

    public void addMarks() {

        try {

            con = DBConnection.getConnection();

            // Student ID

            int studentId = Main.readInt("Enter Student ID : ");

            int courseId = Main.readInt("Enter Course ID : ");

            //----------------------------
            // Check Student Exists
            //----------------------------

            String studentQuery =
                    "SELECT * FROM students WHERE student_id=?";

            ps = con.prepareStatement(studentQuery);

            ps.setInt(1, studentId);

            ResultSet rsStudent = ps.executeQuery();

            if (!rsStudent.next()) {

                System.out.println("Student Not Found.");

                return;

            }

            //----------------------------
            // Check Course Exists
            //----------------------------

            String courseQuery =
                    "SELECT * FROM courses WHERE course_id=?";

            ps = con.prepareStatement(courseQuery);

            ps.setInt(1, courseId);

            ResultSet rsCourse = ps.executeQuery();

            if (!rsCourse.next()) {

                System.out.println("Course Not Found.");

                return;

            }

            //----------------------------
            // Duplicate Marks Check
            //----------------------------

            String duplicate =
                    "SELECT * FROM marks " +
                    "WHERE student_id=? " +
                    "AND course_id=?";

            ps = con.prepareStatement(duplicate);

            ps.setInt(1, studentId);

            ps.setInt(2, courseId);

            ResultSet rsDuplicate = ps.executeQuery();

            if (rsDuplicate.next()) {

                System.out.println("Marks Already Entered.");

                return;

            }

            //----------------------------
            // Enter Marks
            //----------------------------

            int javaMarks = Main.readInt("Enter Java Marks : ");

            if (!Validation.isValidMarks(javaMarks)) {

                System.out.println("Invalid Java Marks.");

                return;

            }

            int sqlMarks = Main.readInt("Enter SQL Marks : ");

            if (!Validation.isValidMarks(sqlMarks)) {

                System.out.println("Invalid SQL Marks.");

                return;

            }

            int jdbcMarks = Main.readInt("Enter JDBC Marks : ");

            if (!Validation.isValidMarks(jdbcMarks)) {

                System.out.println("Invalid JDBC Marks.");

                return;

            }

            int springMarks = Main.readInt("Enter Spring Marks : ");

            if (!Validation.isValidMarks(springMarks)) {

                System.out.println("Invalid Spring Marks.");

                return;

            }

            int total =
                    javaMarks +
                    sqlMarks +
                    jdbcMarks +
                    springMarks;

            double average = total / 4.0;

            //----------------------------
            // Insert Query
            //----------------------------

            String insert =
                    "INSERT INTO marks(student_id,course_id,java_marks,sql_marks,jdbc_marks,spring_marks,total_marks,average_marks) VALUES(?,?,?,?,?,?,?,?)";

            ps = con.prepareStatement(insert);

            ps.setInt(1, studentId);

            ps.setInt(2, courseId);

            ps.setInt(3, javaMarks);

            ps.setInt(4, sqlMarks);

            ps.setInt(5, jdbcMarks);

            ps.setInt(6, springMarks);

            ps.setInt(7, total);

            ps.setDouble(8, average);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("--------------------------------");

                System.out.println("Marks Added Successfully.");

                System.out.println("Total : " + total);

                System.out.println("Average : " + average);

                System.out.println("--------------------------------");

            }

            else {

                System.out.println("Marks Entry Failed.");

            }

        }

        catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }
    
    
    
  //=========================================
 // View Marks (INNER JOIN)
 //=========================================

 public void viewMarks() {

     try {

         con = DBConnection.getConnection();

         String sql =
                 "SELECT " +
                 "m.mark_id, " +
                 "s.student_name, " +
                 "c.course_name, " +
                 "m.java_marks, " +
                 "m.sql_marks, " +
                 "m.jdbc_marks, " +
                 "m.spring_marks, " +
                 "m.total_marks, " +
                 "m.average_marks " +
                 "FROM marks m " +
                 "INNER JOIN students s " +
                 "ON m.student_id = s.student_id " +
                 "INNER JOIN courses c " +
                 "ON m.course_id = c.course_id " +
                 "ORDER BY m.mark_id";

         ps = con.prepareStatement(sql);

         ResultSet rs = ps.executeQuery();

         System.out.println("\n========================================================================================================================================");

         System.out.printf("%-5s %-20s %-20s %-8s %-8s %-8s %-8s %-8s %-10s%n",

                 "ID",

                 "Student",

                 "Course",

                 "Java",

                 "SQL",

                 "JDBC",

                 "Spring",

                 "Total",

                 "Average");

         System.out.println("========================================================================================================================================");

         boolean found = false;

         while (rs.next()) {

             found = true;

             System.out.printf("%-5d %-20s %-20s %-8d %-8d %-8d %-8d %-8d %-10.2f%n",

                     rs.getInt("mark_id"),

                     rs.getString("student_name"),

                     rs.getString("course_name"),

                     rs.getInt("java_marks"),

                     rs.getInt("sql_marks"),

                     rs.getInt("jdbc_marks"),

                     rs.getInt("spring_marks"),

                     rs.getInt("total_marks"),

                     rs.getDouble("average_marks"));

         }

         if (!found) {

             System.out.println("No Marks Records Found.");

         }

         System.out.println("========================================================================================================================================");

     }

     catch (Exception e) {

         System.out.println("Error : " + e.getMessage());

     }

 }
 
 
//=========================================
//Update Marks
//=========================================

public void updateMarks() {

  try {

      con = DBConnection.getConnection();

      int markId = Main.readInt("Enter Mark ID : ");

      // Check Record Exists

      String check =
              "SELECT * FROM marks WHERE mark_id=?";

      ps = con.prepareStatement(check);

      ps.setInt(1, markId);

      ResultSet rs = ps.executeQuery();

      if (!rs.next()) {

          System.out.println("Marks Record Not Found.");

          return;

      }

      // Java Marks

      int javaMarks = Main.readInt("Enter Java Marks : ");

      if (!Validation.isValidMarks(javaMarks)) {

          System.out.println("Invalid Java Marks.");

          return;

      }

      // SQL Marks

      int sqlMarks = Main.readInt("Enter SQL Marks : ");

      if (!Validation.isValidMarks(sqlMarks)) {

          System.out.println("Invalid SQL Marks.");

          return;

      }

      // JDBC Marks

      int jdbcMarks = Main.readInt("Enter JDBC Marks : ");

      if (!Validation.isValidMarks(jdbcMarks)) {

          System.out.println("Invalid JDBC Marks.");

          return;

      }

      // Spring Marks

      int springMarks = Main.readInt("Enter Spring Marks : ");

      if (!Validation.isValidMarks(springMarks)) {

          System.out.println("Invalid Spring Marks.");

          return;

      }

      // Calculate Total

      int total =
              javaMarks +
              sqlMarks +
              jdbcMarks +
              springMarks;

      // Calculate Average

      double average = total / 4.0;

      // Update Query

      String update =
              "UPDATE marks SET " +
              "java_marks=?, " +
              "sql_marks=?, " +
              "jdbc_marks=?, " +
              "spring_marks=?, " +
              "total_marks=?, " +
              "average_marks=? " +
              "WHERE mark_id=?";

      ps = con.prepareStatement(update);

      ps.setInt(1, javaMarks);

      ps.setInt(2, sqlMarks);

      ps.setInt(3, jdbcMarks);

      ps.setInt(4, springMarks);

      ps.setInt(5, total);

      ps.setDouble(6, average);

      ps.setInt(7, markId);

      int rows = ps.executeUpdate();

      if (rows > 0) {

          System.out.println("--------------------------------");

          System.out.println("Marks Updated Successfully.");

          System.out.println("Total : " + total);

          System.out.println("Average : " + average);

          System.out.println("--------------------------------");

      }

      else {

          System.out.println("Update Failed.");

      }

  }

  catch (Exception e) {

      System.out.println("Error : " + e.getMessage());

  }

}



//=========================================
//Delete Marks
//=========================================

public void deleteMarks() {

 try {

     con = DBConnection.getConnection();

     int markId = Main.readInt("Enter Mark ID : ");

     String check =
             "SELECT * FROM marks WHERE mark_id=?";

     ps = con.prepareStatement(check);

     ps.setInt(1, markId);

     ResultSet rs = ps.executeQuery();

     if (!rs.next()) {

         System.out.println("Marks Record Not Found.");

         return;

     }

     System.out.print("Are you sure? (yes/no) : ");

     String choice = sc.nextLine();

     if (!choice.equalsIgnoreCase("yes")) {

         System.out.println("Delete Cancelled.");

         return;

     }

     String delete =
             "DELETE FROM marks WHERE mark_id=?";

     ps = con.prepareStatement(delete);

     ps.setInt(1, markId);

     int rows = ps.executeUpdate();

     if (rows > 0) {

         System.out.println("--------------------------------");

         System.out.println("Marks Deleted Successfully.");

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
//Total Marks Records
//=========================================

public void marksCount() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT COUNT(*) AS total FROM marks";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     if (rs.next()) {

         System.out.println("--------------------------------");

         System.out.println("Total Marks Records : "
                 + rs.getInt("total"));

         System.out.println("--------------------------------");

     }

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}


//=========================================
//Result Generation
//=========================================

public void resultGeneration() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT " +
             "s.student_name, " +
             "c.course_name, " +
             "m.java_marks, " +
             "m.sql_marks, " +
             "m.jdbc_marks, " +
             "m.spring_marks, " +
             "m.total_marks, " +
             "m.average_marks, " +

             "CASE " +
             "WHEN m.average_marks >= 90 THEN 'A+' " +
             "WHEN m.average_marks >= 80 THEN 'A' " +
             "WHEN m.average_marks >= 70 THEN 'B' " +
             "WHEN m.average_marks >= 60 THEN 'C' " +
             "ELSE 'F' " +
             "END AS grade, " +

             "CASE " +
             "WHEN m.java_marks >=35 " +
             "AND m.sql_marks >=35 " +
             "AND m.jdbc_marks >=35 " +
             "AND m.spring_marks >=35 " +
             "THEN 'PASS' " +
             "ELSE 'FAIL' " +
             "END AS result " +

             "FROM marks m " +

             "INNER JOIN students s " +
             "ON m.student_id=s.student_id " +

             "INNER JOIN courses c " +
             "ON m.course_id=c.course_id " +

             "ORDER BY m.average_marks DESC";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     System.out.println();

     System.out.println("===================================================================================================================================================================");

     System.out.printf("%-18s %-20s %-6s %-6s %-6s %-8s %-8s %-8s %-8s %-8s%n",

             "Student",

             "Course",

             "Java",

             "SQL",

             "JDBC",

             "Spring",

             "Total",

             "Average",

             "Grade",

             "Result");

     System.out.println("===================================================================================================================================================================");

     while (rs.next()) {

         System.out.printf("%-18s %-20s %-6d %-6d %-6d %-8d %-8d %-8.2f %-8s %-8s%n",

                 rs.getString("student_name"),

                 rs.getString("course_name"),

                 rs.getInt("java_marks"),

                 rs.getInt("sql_marks"),

                 rs.getInt("jdbc_marks"),

                 rs.getInt("spring_marks"),

                 rs.getInt("total_marks"),

                 rs.getDouble("average_marks"),

                 rs.getString("grade"),

                 rs.getString("result"));

     }

     System.out.println("===================================================================================================================================================================");

 }

 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}


//=========================================
//Topper Report
//=========================================

public void topperReport() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT s.student_name,c.course_name,m.total_marks,m.average_marks " +
             "FROM marks m " +
             "INNER JOIN students s ON m.student_id=s.student_id " +
             "INNER JOIN courses c ON m.course_id=c.course_id " +
             "ORDER BY m.total_marks DESC LIMIT 1";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     System.out.println("\n========== TOPPER REPORT ==========");

     if (rs.next()) {

         System.out.println("Student Name : " + rs.getString("student_name"));
         System.out.println("Course       : " + rs.getString("course_name"));
         System.out.println("Total Marks  : " + rs.getInt("total_marks"));
         System.out.println("Average      : " + rs.getDouble("average_marks"));

     }
     else {

         System.out.println("No Records Found.");

     }

     System.out.println("===================================");

 }

 catch (Exception e) {

     System.out.println(e.getMessage());

 }

}


//=========================================
//Highest Marks Report
//=========================================

public void highestMarksReport() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT MAX(total_marks) AS highest FROM marks";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     if (rs.next()) {

         System.out.println("--------------------------------");

         System.out.println("Highest Marks : "
                 + rs.getInt("highest"));

         System.out.println("--------------------------------");

     }

 }

 catch (Exception e) {

     System.out.println(e.getMessage());

 }

}


//=========================================
//Lowest Marks Report
//=========================================

public void lowestMarksReport() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT MIN(total_marks) AS lowest FROM marks";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     if (rs.next()) {

         System.out.println("--------------------------------");

         System.out.println("Lowest Marks : "
                 + rs.getInt("lowest"));

         System.out.println("--------------------------------");

     }

 }

 catch (Exception e) {

     System.out.println(e.getMessage());

 }

}




//=========================================
//Average Marks Report
//=========================================

public void averageMarksReport() {

 try {

     con = DBConnection.getConnection();

     String sql =
             "SELECT ROUND(AVG(total_marks),2) AS average FROM marks";

     ps = con.prepareStatement(sql);

     ResultSet rs = ps.executeQuery();

     if (rs.next()) {

         System.out.println("--------------------------------");

         System.out.println("Average Marks : "
                 + rs.getDouble("average"));

         System.out.println("--------------------------------");

     }

 }

 catch (Exception e) {

     System.out.println(e.getMessage());

 }

}






















 
 

}