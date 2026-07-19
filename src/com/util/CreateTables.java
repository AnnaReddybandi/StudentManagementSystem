package com.util;



import java.sql.Connection;
import java.sql.Statement;

import com.connection.DBConnection;



public class CreateTables {

    public static void createTables() {

        try {

            Connection con = DBConnection.getConnection();

            Statement stmt = con.createStatement();

            // STUDENTS TABLE
            String students = """
                CREATE TABLE IF NOT EXISTS students(
                    student_id INT PRIMARY KEY AUTO_INCREMENT,
                    student_name VARCHAR(50) NOT NULL,
                    email VARCHAR(100) UNIQUE NOT NULL,
                    phone VARCHAR(10) UNIQUE NOT NULL,
                    gender VARCHAR(10) NOT NULL,
                    age INT CHECK(age >= 18),
                    city VARCHAR(50),
                    registration_date DATE DEFAULT (CURRENT_DATE)
                )
            """;

            // COURSES TABLE
            String courses = """
                CREATE TABLE IF NOT EXISTS courses(
                    course_id INT PRIMARY KEY AUTO_INCREMENT,
                    course_name VARCHAR(100) UNIQUE NOT NULL,
                    duration INT NOT NULL,
                    fees DECIMAL(10,2) CHECK(fees > 0)
                )
            """;

            // ENROLLMENTS TABLE
            String enrollments = """
                CREATE TABLE IF NOT EXISTS enrollments(
                    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
                    student_id INT,
                    course_id INT,
                    enrollment_date DATE DEFAULT (CURRENT_DATE),

                    CONSTRAINT fk_student
                    FOREIGN KEY(student_id)
                    REFERENCES students(student_id)
                    ON DELETE CASCADE
                    ON UPDATE CASCADE,

                    CONSTRAINT fk_course
                    FOREIGN KEY(course_id)
                    REFERENCES courses(course_id)
                    ON DELETE CASCADE
                    ON UPDATE CASCADE
                )
            """;

            // ATTENDANCE TABLE
            String attendance = """
                CREATE TABLE IF NOT EXISTS attendance(
                    attendance_id INT PRIMARY KEY AUTO_INCREMENT,
                    student_id INT,
                    course_id INT,
                    attendance_date DATE,
                    status VARCHAR(10),

                    CONSTRAINT fk_att_student
                    FOREIGN KEY(student_id)
                    REFERENCES students(student_id)
                    ON DELETE CASCADE,

                    CONSTRAINT fk_att_course
                    FOREIGN KEY(course_id)
                    REFERENCES courses(course_id)
                    ON DELETE CASCADE
                )
            """;

            // MARKS TABLE
            String marks = """
                CREATE TABLE IF NOT EXISTS marks(
                    mark_id INT PRIMARY KEY AUTO_INCREMENT,
                    student_id INT,
                    course_id INT,

                    java_marks INT CHECK(java_marks BETWEEN 0 AND 100),
                    sql_marks INT CHECK(sql_marks BETWEEN 0 AND 100),
                    jdbc_marks INT CHECK(jdbc_marks BETWEEN 0 AND 100),
                    spring_marks INT CHECK(spring_marks BETWEEN 0 AND 100),
                    total_marks INT CHECK(total_marks BETWEEN 0 AND 400),
                    average_marks DECIMAL(5,2) CHECK(average_marks BETWEEN 0 AND 100),

                    CONSTRAINT fk_mark_student
                    FOREIGN KEY(student_id)
                    REFERENCES students(student_id)
                    ON DELETE CASCADE,

                    CONSTRAINT fk_mark_course
                    FOREIGN KEY(course_id)
                    REFERENCES courses(course_id)
                    ON DELETE CASCADE
                )
            """;

            stmt.executeUpdate(students);
            stmt.executeUpdate(courses);
            stmt.executeUpdate(enrollments);
            stmt.executeUpdate(attendance);
            stmt.executeUpdate(marks);

            System.out.println("--------------------------------");
            System.out.println("All Tables Created Successfully.");
            System.out.println("--------------------------------");

            stmt.close();

        } catch (Exception e) {

            System.out.println("Error Creating Tables");
            e.printStackTrace();

        }

    }

    public static void main(String[] args) {

        createTables();

    }

}