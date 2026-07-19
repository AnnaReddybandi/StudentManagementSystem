package com.model;



import java.sql.Date;

public class Attendance {

    private int attendanceId;
    private int studentId;
    private int courseId;
    private Date attendanceDate;
    private String status;

    public Attendance() {
    }

    public Attendance(int attendanceId,
                      int studentId,
                      int courseId,
                      Date attendanceDate,
                      String status) {

        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.attendanceDate = attendanceDate;
        this.status = status;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public Date getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(Date attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return attendanceId + " | Student : " + studentId +
                " | Course : " + courseId +
                " | " + attendanceDate +
                " | " + status;
    }

}