package com.model;



import java.sql.Date;

public class Student {

    private int studentId;
    private String studentName;
    private String email;
    private String phone;
    private String gender;
    private int age;
    private String city;
    private Date registrationDate;

    public Student() {
    }

    public Student(int studentId, String studentName, String email,
                   String phone, String gender, int age,
                   String city, Date registrationDate) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.age = age;
        this.city = city;
        this.registrationDate = registrationDate;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Override
    public String toString() {
        return studentId + " | " + studentName + " | " + email + " | "
                + phone + " | " + gender + " | " + age + " | "
                + city + " | " + registrationDate;
    }
}