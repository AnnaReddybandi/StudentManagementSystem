package com.service;



public class Validation {

    // Name Validation
    public static boolean isValidName(String name) {

        return name != null && name.trim().matches("[A-Za-z ]{3,30}");
    }

    // Email Validation
    public static boolean isValidEmail(String email) {

        return email != null && email.trim().matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    // Phone Validation
    public static boolean isValidPhone(String phone) {

        return phone != null && phone.trim().matches("[6-9][0-9]{9}");
    }

    // Age Validation
    public static boolean isValidAge(int age) {

        return age >= 18 && age <= 60;
    }

    // Gender Validation
    public static boolean isValidGender(String gender) {

        return gender != null && (gender.equalsIgnoreCase("Male")
                || gender.equalsIgnoreCase("Female"));
    }

    // City Validation
    public static boolean isValidCity(String city) {

        return city != null && city.trim().matches("[A-Za-z ]{3,30}");
    }

    // Course Name Validation
    public static boolean isValidCourse(String course) {

        return course != null && course.trim().matches("[A-Za-z ]{3,50}");
    }

    // Duration Validation
    public static boolean isValidDuration(int duration) {

        return duration > 0 && duration <= 24;
    }

    // Fees Validation
    public static boolean isValidFees(double fees) {

        return fees > 0;
    }

    // Marks Validation
    public static boolean isValidMarks(int marks) {

        return marks >= 0 && marks <= 100;
    }

    // Attendance Validation
    public static boolean isValidStatus(String status) {

        return status != null && (status.equalsIgnoreCase("Present")
                || status.equalsIgnoreCase("Absent"));
    }

}