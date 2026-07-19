package com.model;



public class Marks {

    private int markId;
    private int studentId;
    private int courseId;
    private int javaMarks;
    private int sqlMarks;
    private int projectMarks;

    public Marks() {
    }

    public Marks(int markId,
                 int studentId,
                 int courseId,
                 int javaMarks,
                 int sqlMarks,
                 int projectMarks) {

        this.markId = markId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.javaMarks = javaMarks;
        this.sqlMarks = sqlMarks;
        this.projectMarks = projectMarks;
    }

    public int getMarkId() {
        return markId;
    }

    public void setMarkId(int markId) {
        this.markId = markId;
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

    public int getJavaMarks() {
        return javaMarks;
    }

    public void setJavaMarks(int javaMarks) {
        this.javaMarks = javaMarks;
    }

    public int getSqlMarks() {
        return sqlMarks;
    }

    public void setSqlMarks(int sqlMarks) {
        this.sqlMarks = sqlMarks;
    }

    public int getProjectMarks() {
        return projectMarks;
    }

    public void setProjectMarks(int projectMarks) {
        this.projectMarks = projectMarks;
    }

    @Override
    public String toString() {

        return markId + " | Student : " + studentId +
                " | Course : " + courseId +
                " | Java : " + javaMarks +
                " | SQL : " + sqlMarks +
                " | Project : " + projectMarks;
    }

}