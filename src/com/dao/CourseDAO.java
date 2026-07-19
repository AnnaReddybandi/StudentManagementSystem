package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.Main;
import com.connection.DBConnection;
import com.model.Course;
import com.service.Validation;

public class CourseDAO {

    Connection con;
    PreparedStatement ps;
    Scanner sc = Main.SCANNER;

    // ==========================
    // Add Course
    // ==========================

    public void addCourse() {

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed.");
                return;
            }

            Course course = new Course();

            System.out.print("Enter Course Name : ");
            String courseName = sc.nextLine();

            if (!Validation.isValidCourse(courseName)) {
                System.out.println("Invalid Course Name.");
                return;
            }

            course.setCourseName(courseName);

            int duration = Main.readInt("Enter Duration (Months) : ");

            if (!Validation.isValidDuration(duration)) {
                System.out.println("Invalid Duration.");
                return;
            }

            course.setDuration(duration);

            double fees = Main.readDouble("Enter Fees : ");

            if (!Validation.isValidFees(fees)) {
                System.out.println("Invalid Fees.");
                return;
            }

            course.setFees(fees);

            String sql =
                    "INSERT INTO courses(course_name,duration,fees) VALUES(?,?,?)";

            ps = con.prepareStatement(sql);

            ps.setString(1, course.getCourseName());
            ps.setInt(2, course.getDuration());
            ps.setDouble(3, course.getFees());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\n--------------------------------");
                System.out.println("Course Added Successfully");
                System.out.println("--------------------------------");

            } else {

                System.out.println("Course Not Added.");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    // ==========================
    // View Courses
    // ==========================

    public void viewCourses() {

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT * FROM courses";

            ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================================");
            System.out.printf("%-10s %-25s %-15s %-10s%n",
                    "ID",
                    "Course Name",
                    "Duration",
                    "Fees");
            System.out.println("==============================================================");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.printf("%-10d %-25s %-15d ₹%-10.2f%n",

                        rs.getInt("course_id"),

                        rs.getString("course_name"),

                        rs.getInt("duration"),

                        rs.getDouble("fees"));
            }

            if (!found) {
                System.out.println("No Courses Found.");
            }

            System.out.println("==============================================================");

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    // ==========================
    // Search Course By ID
    // ==========================

    public void searchCourseById() {

        try {

            con = DBConnection.getConnection();

            int id = Main.readInt("Enter Course ID : ");

            String sql = "SELECT * FROM courses WHERE course_id=?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== COURSE DETAILS ==========");

                System.out.println("Course ID   : " + rs.getInt("course_id"));
                System.out.println("Course Name : " + rs.getString("course_name"));
                System.out.println("Duration    : " + rs.getInt("duration") + " Months");
                System.out.println("Fees        : ₹" + rs.getDouble("fees"));

                System.out.println("====================================");

            } else {

                System.out.println("Course Not Found.");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    // ==========================
    // Update Course
    // ==========================

    public void updateCourse() {

        try {

            con = DBConnection.getConnection();

            int id = Main.readInt("Enter Course ID To Update : ");

            String check = "SELECT * FROM courses WHERE course_id=?";

            ps = con.prepareStatement(check);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Course Not Found.");
                return;

            }

            System.out.print("Enter New Course Name : ");
            String courseName = sc.nextLine();

            if (!Validation.isValidCourse(courseName)) {

                System.out.println("Invalid Course Name.");
                return;

            }

            int duration = Main.readInt("Enter New Duration : ");

            if (!Validation.isValidDuration(duration)) {

                System.out.println("Invalid Duration.");
                return;

            }

            double fees = Main.readDouble("Enter New Fees : ");

            if (!Validation.isValidFees(fees)) {

                System.out.println("Invalid Fees.");
                return;

            }

            String sql =
                    "UPDATE courses SET course_name=?, duration=?, fees=? WHERE course_id=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, courseName);
            ps.setInt(2, duration);
            ps.setDouble(3, fees);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\n--------------------------------");
                System.out.println("Course Updated Successfully");
                System.out.println("--------------------------------");

            } else {

                System.out.println("Update Failed.");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    // ==========================
    // Delete Course
    // ==========================

    public void deleteCourse() {

        try {

            con = DBConnection.getConnection();

            int id = Main.readInt("Enter Course ID To Delete : ");

            String check = "SELECT * FROM courses WHERE course_id=?";

            ps = con.prepareStatement(check);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Course Not Found.");
                return;

            }

            System.out.print("Are You Sure (yes/no) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("yes")) {

                System.out.println("Delete Cancelled.");
                return;

            }

            String sql = "DELETE FROM courses WHERE course_id=?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\n--------------------------------");
                System.out.println("Course Deleted Successfully");
                System.out.println("--------------------------------");

            } else {

                System.out.println("Delete Failed.");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

    // ==========================
    // Course Count
    // ==========================

    public void courseCount() {

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) AS total FROM courses";

            ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n--------------------------------");
                System.out.println("Total Courses : " + rs.getInt("total"));
                System.out.println("--------------------------------");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

}