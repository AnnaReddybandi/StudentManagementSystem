package com;


import java.util.Scanner;

import com.dao.StudentDAO;
import com.dao.CourseDAO;
import com.dao.EnrollmentDAO;
import com.dao.AttendanceDAO;  
import com.dao.MarksDAO;
import com.util.CreateTables;

public class Main {

    public static final Scanner SCANNER = new Scanner(System.in);

    public static int readInt(String prompt) {

        while (true) {

            try {

                System.out.print(prompt);
                String input = SCANNER.nextLine().trim();

                if (input.isEmpty()) {
                    throw new NumberFormatException("Empty input");
                }

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            }

        }

    }

    public static void main(String[] args) {

        Scanner sc = SCANNER;

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
        AttendanceDAO attendanceDAO = new AttendanceDAO();
        MarksDAO marksDAO = new MarksDAO();

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Create Database Tables");
            System.out.println("2. Student Management");
            System.out.println("3. Course Management");
            System.out.println("4. Enrollment Management");
            System.out.println("5. Attendance Management");
            System.out.println("6. Marks Management");
            System.out.println("7. Exit");
            System.out.println("==========================================");

            int choice = readInt("Enter Choice : ");

            switch (choice) {

                case 1:

                    CreateTables.createTables();
                    break;

                case 2:

                    studentMenu(studentDAO, sc);
                    break;

                case 3:

                    courseMenu(courseDAO, sc);
                    break;

                case 4:

                    enrollmentMenu(enrollmentDAO, sc);
                    break;

                case 5:

                    attendanceMenu(attendanceDAO, sc);
                    break;

                case 6:

                    marksMenu(marksDAO, sc);
                    break;

                case 7:

                    System.out.println("Thank You...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

    //=========================================
    // Student Menu
    //=========================================

    public static void studentMenu(StudentDAO studentDAO, Scanner sc) {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("         STUDENT MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Student Count");
            System.out.println("7. Back");
            System.out.println("==========================================");

            int choice = readInt("Enter Choice : ");

            switch (choice) {

                case 1:

                    studentDAO.addStudent();
                    break;

                case 2:

                    studentDAO.viewStudents();
                    break;

                case 3:

                    studentDAO.searchStudentById();
                    break;

                case 4:

                    studentDAO.updateStudent();
                    break;

                case 5:

                    studentDAO.deleteStudent();
                    break;

                case 6:

                    studentDAO.studentCount();
                    break;

                case 7:

                    return;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }
    
    
    public static void courseMenu(CourseDAO courseDAO, Scanner sc) {

        while (true) {

            System.out.println("\n===== COURSE MANAGEMENT =====");

            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Course Count");
            System.out.println("7. Back");

            int choice = readInt("Enter Choice : ");

            switch (choice) {

            case 1:
                courseDAO.addCourse();
                break;

            case 2:
                courseDAO.viewCourses();
                break;

            case 3:
                courseDAO.searchCourseById();
                break;

            case 4:
                courseDAO.updateCourse();
                break;

            case 5:
                courseDAO.deleteCourse();
                break;

            case 6:
                courseDAO.courseCount();
                break;

            case 7:
                return;

            default:
                System.out.println("Invalid Choice");

            }

        }

    }
    
    public static void enrollmentMenu(EnrollmentDAO enrollmentDAO, Scanner sc) {

        while (true) {

            System.out.println("\n===== ENROLLMENT MANAGEMENT =====");

            System.out.println("1. Enroll Student");
            System.out.println("2. View Enrollments");
            System.out.println("3. Search Enrollment");
            System.out.println("4. Delete Enrollment");
            System.out.println("5. Enrollment Count");
            System.out.println("6. Back");

            int choice = readInt("Enter Choice : ");

            switch (choice) {

            case 1:
                enrollmentDAO.enrollStudent();
                break;

            case 2:
                enrollmentDAO.viewEnrollments();
                break;

            case 3:
                enrollmentDAO.searchEnrollmentByStudentId();
                break;

            case 4:
                enrollmentDAO.deleteEnrollment();
                break;

            case 5:
                enrollmentDAO.enrollmentCount();
                break;

            case 6:
                return;

            default:
                System.out.println("Invalid Choice");

            }

        }

    }
    
    
    public static void attendanceMenu(AttendanceDAO attendanceDAO, Scanner sc) {

        while (true) {

            System.out.println("\n===== ATTENDANCE MANAGEMENT =====");

            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Update Attendance");
            System.out.println("4. Delete Attendance");
            System.out.println("5. Attendance Count");
            System.out.println("6. Attendance Percentage");
            System.out.println("7. Back");

            int choice = readInt("Enter Choice : ");

            switch (choice) {

            case 1:
                attendanceDAO.markAttendance();
                break;

            case 2:
                attendanceDAO.viewAttendance();
                break;

            case 3:
                attendanceDAO.updateAttendance();
                break;

            case 4:
                attendanceDAO.deleteAttendance();
                break;

            case 5:
                attendanceDAO.attendanceCount();
                break;

            case 6:
                attendanceDAO.attendancePercentage();
                break;

            case 7:
                return;

            default:
                System.out.println("Invalid Choice");

            }

        }

    }
    
    public static void marksMenu(MarksDAO marksDAO, Scanner sc) {

        while (true) {

            System.out.println("\n===== MARKS MANAGEMENT =====");

            System.out.println("1. Add Marks");
            System.out.println("2. View Marks");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Marks");
            System.out.println("5. Marks Count");
            System.out.println("6. Result Generation");
            System.out.println("7. Topper Report");
            System.out.println("8. Highest Marks");
            System.out.println("9. Lowest Marks");
            System.out.println("10. Average Marks");
            System.out.println("11. Back");

            int choice = readInt("Enter Choice : ");

            switch (choice) {

            case 1:
                marksDAO.addMarks();
                break;

            case 2:
                marksDAO.viewMarks();
                break;

            case 3:
                marksDAO.updateMarks();
                break;

            case 4:
                marksDAO.deleteMarks();
                break;

            case 5:
                marksDAO.marksCount();
                break;

            case 6:
                marksDAO.resultGeneration();
                break;

            case 7:
                marksDAO.topperReport();
                break;

            case 8:
                marksDAO.highestMarksReport();
                break;

            case 9:
                marksDAO.lowestMarksReport();
                break;

            case 10:
                marksDAO.averageMarksReport();
                break;

            case 11:
                return;

            default:
                System.out.println("Invalid Choice");

            }

        }

    }

    public static double readDouble(String prompt) {

        while (true) {

            try {

                System.out.print(prompt);

                return Double.parseDouble(SCANNER.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Number. Try Again.");

            }

        }

    }
    
    
    

}