package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private int courseId;

    @Column(name = "course_name", nullable = false, length = 100)
    private String courseName;

    @Column(name = "course_description", length = 500)
    private String courseDescription;

    @Column(name = "course_date")
    private LocalDate courseDate;

    @Column(name = "course_status", length = 50)
    private String courseStatus;

    @Column(name = "course_duration", length = 50)
    private String courseDuration;

    @Column(name = "course_instructor", length = 100)
    private String courseInstructor;

    @Column(name = "course_credits")
    private int courseCredits;

    // ------------------- Constructors -------------------

    public Course() {
    }

    public Course(String courseName, String courseDescription, LocalDate courseDate,
                  String courseStatus, String courseDuration,
                  String courseInstructor, int courseCredits) {
        this.courseName        = courseName;
        this.courseDescription = courseDescription;
        this.courseDate        = courseDate;
        this.courseStatus      = courseStatus;
        this.courseDuration    = courseDuration;
        this.courseInstructor  = courseInstructor;
        this.courseCredits     = courseCredits;
    }

    // ------------------- Getters & Setters -------------------

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseDescription() {
        return courseDescription;
    }

    public void setCourseDescription(String courseDescription) {
        this.courseDescription = courseDescription;
    }

    public LocalDate getCourseDate() {
        return courseDate;
    }

    public void setCourseDate(LocalDate courseDate) {
        this.courseDate = courseDate;
    }

    public String getCourseStatus() {
        return courseStatus;
    }

    public void setCourseStatus(String courseStatus) {
        this.courseStatus = courseStatus;
    }

    public String getCourseDuration() {
        return courseDuration;
    }

    public void setCourseDuration(String courseDuration) {
        this.courseDuration = courseDuration;
    }

    public String getCourseInstructor() {
        return courseInstructor;
    }

    public void setCourseInstructor(String courseInstructor) {
        this.courseInstructor = courseInstructor;
    }

    public int getCourseCredits() {
        return courseCredits;
    }

    public void setCourseCredits(int courseCredits) {
        this.courseCredits = courseCredits;
    }

    // ------------------- toString -------------------

    @Override
    public String toString() {
        return "============================\n" +
               "  Course Details\n" +
               "============================\n" +
               "  ID          : " + courseId          + "\n" +
               "  Name        : " + courseName        + "\n" +
               "  Description : " + courseDescription + "\n" +
               "  Date        : " + courseDate        + "\n" +
               "  Status      : " + courseStatus      + "\n" +
               "  Duration    : " + courseDuration    + "\n" +
               "  Instructor  : " + courseInstructor  + "\n" +
               "  Credits     : " + courseCredits     + "\n" +
               "============================";
    }
}
