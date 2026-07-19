package com.dao;

import java.sql.ResultSet;

import com.Main;
import com.connection.DBConnection;
import com.model.Student;
import com.service.Validation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentDAO {

    Connection con;
    PreparedStatement ps;
    Scanner sc = Main.SCANNER;

    // ==============================
    // Add Student
    // ==============================

    public void addStudent() {

        try {

            con = DBConnection.getConnection();

            Student student = new Student();

            // ---------------- Name ----------------

            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            if (!Validation.isValidName(name)) {
                System.out.println("Invalid Name.");
                return;
            }

            student.setStudentName(name);

            // ---------------- Email ----------------

            System.out.print("Enter Email : ");
            String email = sc.nextLine();

            if (!Validation.isValidEmail(email)) {
                System.out.println("Invalid Email.");
                return;
            }

            student.setEmail(email);

            // ---------------- Phone ----------------

            System.out.print("Enter Phone Number : ");
            String phone = sc.nextLine();

            if (!Validation.isValidPhone(phone)) {
                System.out.println("Invalid Phone Number.");
                return;
            }

            student.setPhone(phone);

            // ---------------- Gender ----------------

            System.out.print("Enter Gender (Male/Female) : ");
            String gender = sc.nextLine();

            if (!Validation.isValidGender(gender)) {
                System.out.println("Invalid Gender.");
                return;
            }

            student.setGender(gender);

            // ---------------- Age ----------------

            System.out.print("Enter Age : ");
            int age = sc.nextInt();
            sc.nextLine();

            if (!Validation.isValidAge(age)) {
                System.out.println("Invalid Age.");
                return;
            }

            student.setAge(age);

            // ---------------- City ----------------

            System.out.print("Enter City : ");
            String city = sc.nextLine();

            if (!Validation.isValidCity(city)) {
                System.out.println("Invalid City.");
                return;
            }

            student.setCity(city);

            String sql = "INSERT INTO students(student_name,email,phone,gender,age,city) VALUES(?,?,?,?,?,?)";

            ps = con.prepareStatement(sql);

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getGender());
            ps.setInt(5, student.getAge());
            ps.setString(6, student.getCity());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("-----------------------------------");
                System.out.println("Student Registered Successfully");
                System.out.println("-----------------------------------");

            } else {

                System.out.println("Student Registration Failed");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }
    
    
 // ==============================
 // View All Students
 // ==============================

 public void viewStudents() {

     try {

         con = DBConnection.getConnection();

         String sql = "SELECT * FROM students";

         ps = con.prepareStatement(sql);

         ResultSet rs = ps.executeQuery();

         System.out.println("\n-----------------------------------------------------------------------------------------------");
         System.out.printf("%-5s %-20s %-25s %-12s %-8s %-5s %-15s %-12s%n",
                 "ID", "Name", "Email", "Phone", "Gender", "Age", "City", "Reg Date");
         System.out.println("-----------------------------------------------------------------------------------------------");

         boolean found = false;

         while (rs.next()) {

             found = true;

             System.out.printf("%-5d %-20s %-25s %-12s %-8s %-5d %-15s %-12s%n",

                     rs.getInt("student_id"),

                     rs.getString("student_name"),

                     rs.getString("email"),

                     rs.getString("phone"),

                     rs.getString("gender"),

                     rs.getInt("age"),

                     rs.getString("city"),

                     rs.getDate("registration_date"));

         }

         if (!found) {

             System.out.println("No Students Found.");

         }

         System.out.println("-----------------------------------------------------------------------------------------------");

     } catch (Exception e) {

         System.out.println("Error : " + e.getMessage());

     }

 }
 
//==============================
//Search Student By ID
//==============================

public void searchStudentById() {

  try {

      con = DBConnection.getConnection();

      System.out.print("Enter Student ID : ");

      int id = sc.nextInt();

      sc.nextLine();

      String sql = "SELECT * FROM students WHERE student_id=?";

      ps = con.prepareStatement(sql);

      ps.setInt(1, id);

      ResultSet rs = ps.executeQuery();

      if (rs.next()) {

          System.out.println("\n========== Student Details ==========");

          System.out.println("Student ID   : " + rs.getInt("student_id"));

          System.out.println("Name         : " + rs.getString("student_name"));

          System.out.println("Email        : " + rs.getString("email"));

          System.out.println("Phone        : " + rs.getString("phone"));

          System.out.println("Gender       : " + rs.getString("gender"));

          System.out.println("Age          : " + rs.getInt("age"));

          System.out.println("City         : " + rs.getString("city"));

          System.out.println("Registered   : " + rs.getDate("registration_date"));

          System.out.println("=====================================");

      } else {

          System.out.println("Student Not Found.");

      }

  } catch (Exception e) {

      System.out.println("Error : " + e.getMessage());

  }

}

//==============================
//Update Student
//==============================

public void updateStudent() {

 try {

     con = DBConnection.getConnection();

     System.out.print("Enter Student ID to Update : ");
     int id = sc.nextInt();
     sc.nextLine();

     // Check Student Exists
     String checkQuery = "SELECT * FROM students WHERE student_id=?";

     ps = con.prepareStatement(checkQuery);
     ps.setInt(1, id);

     ResultSet rs = ps.executeQuery();

     if (!rs.next()) {

         System.out.println("Student Not Found.");
         return;

     }

     Student student = new Student();

     student.setStudentId(id);

     // ---------------- Name ----------------

     System.out.print("Enter New Name : ");
     String name = sc.nextLine();

     if (!Validation.isValidName(name)) {

         System.out.println("Invalid Name");
         return;

     }

     student.setStudentName(name);

     // ---------------- Email ----------------

     System.out.print("Enter New Email : ");
     String email = sc.nextLine();

     if (!Validation.isValidEmail(email)) {

         System.out.println("Invalid Email");
         return;

     }

     student.setEmail(email);

     // ---------------- Phone ----------------

     System.out.print("Enter New Phone : ");
     String phone = sc.nextLine();

     if (!Validation.isValidPhone(phone)) {

         System.out.println("Invalid Phone Number");
         return;

     }

     student.setPhone(phone);

     // ---------------- Gender ----------------

     System.out.print("Enter Gender (Male/Female) : ");
     String gender = sc.nextLine();

     if (!Validation.isValidGender(gender)) {

         System.out.println("Invalid Gender");
         return;

     }

     student.setGender(gender);

     // ---------------- Age ----------------

     System.out.print("Enter Age : ");
     int age = sc.nextInt();
     sc.nextLine();

     if (!Validation.isValidAge(age)) {

         System.out.println("Invalid Age");
         return;

     }

     student.setAge(age);

     // ---------------- City ----------------

     System.out.print("Enter City : ");
     String city = sc.nextLine();

     if (!Validation.isValidCity(city)) {

         System.out.println("Invalid City");
         return;

     }

     student.setCity(city);

     // Update Query

     String updateQuery =
             "UPDATE students SET student_name=?, email=?, phone=?, gender=?, age=?, city=? WHERE student_id=?";

     ps = con.prepareStatement(updateQuery);

     ps.setString(1, student.getStudentName());
     ps.setString(2, student.getEmail());
     ps.setString(3, student.getPhone());
     ps.setString(4, student.getGender());
     ps.setInt(5, student.getAge());
     ps.setString(6, student.getCity());
     ps.setInt(7, student.getStudentId());

     int rows = ps.executeUpdate();

     if (rows > 0) {

         System.out.println("--------------------------------");
         System.out.println("Student Updated Successfully.");
         System.out.println("--------------------------------");

     } else {

         System.out.println("Update Failed.");

     }

 } catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}

//==============================
//Delete Student
//==============================

public void deleteStudent() {

 try {

     con = DBConnection.getConnection();

     System.out.print("Enter Student ID to Delete : ");

     int id = sc.nextInt();

     sc.nextLine();

     // Check Student Exists

     String checkQuery = "SELECT * FROM students WHERE student_id=?";

     ps = con.prepareStatement(checkQuery);

     ps.setInt(1, id);

     ResultSet rs = ps.executeQuery();

     if (!rs.next()) {

         System.out.println("Student Not Found.");

         return;

     }

     System.out.print("Are you sure? (yes/no) : ");

     String choice = sc.nextLine();

     if (!choice.equalsIgnoreCase("yes")) {

         System.out.println("Delete Cancelled.");

         return;

     }

     String deleteQuery = "DELETE FROM students WHERE student_id=?";

     ps = con.prepareStatement(deleteQuery);

     ps.setInt(1, id);

     int rows = ps.executeUpdate();

     if (rows > 0) {

         System.out.println("--------------------------------");

         System.out.println("Student Deleted Successfully.");

         System.out.println("--------------------------------");

     } else {

         System.out.println("Delete Failed.");

     }

 } catch (Exception e) {

     System.out.println("Error : " + e.getMessage());

 }

}


public void studentCount() {

    try {

        con = DBConnection.getConnection();

        String sql = "SELECT COUNT(*) AS total FROM students";

        ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("--------------------------------");
            System.out.println("Total Students : " + rs.getInt("total"));
            System.out.println("--------------------------------");

        }

    } catch (Exception e) {

        System.out.println("Error : " + e.getMessage());

    }

}
  












}