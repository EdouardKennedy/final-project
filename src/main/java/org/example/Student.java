package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import util.Util;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * Adds the course to registeredCourses, adds the student to the course's registeredStudent list and
     * appends a null for the scores of each assignment of the course
     * @param course The input course
     * @return False if the course is already in registeredCourses else return true
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        course.getFinalScores().add(null);

        return true;
    }

    /**
     * Removes the input course from registeredCourses and removes the student from the course's registeredStudents
     * @param course The input course
     * @return False if the input course was not in registeredCourses else return true
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int studentIdx = course.getRegisteredStudents().indexOf(this);
        course.getFinalScores().remove(studentIdx);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(studentIdx);
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[";

        for (Course course : registeredCourses) {
            message += "courseId='" + course.getCourseId() + '\'' +
                 "courseName='" + course.getCourseName() + '\'' +
                 "departmentName='" + course.getDepartment().getDepartmentName() + '\'' + ", ";
        }

        message += ']';

        return message;
    }
}
