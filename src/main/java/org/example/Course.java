package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private ArrayList<Integer> finalScores;
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Returns true if the sum of the weight of all assignments is 100 else return false
     * @return True if the sum of the weight of all assignments is 100 else return false
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return sum == 100;
    }

    /**
     * Adds the input student to students, adds a null element to each assignment and adds a null element to finalScores
     * @param student The input student
     * @return False if student is already in students else return true
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * Return the average scores of students
     * @return The average scores of students
     */
    public int[] calcStudentsAverages() {
        int[] averageScores = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            for (Assignment assignment : assignments) {
                averageScores[i] += assignment.getScores().get(i) * assignment.getWeight();
            }
            averageScores[i] /= 100;
        }

        return averageScores;
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName The name of the assignment
     * @param weight The weight of the assignment
     * @return True
     */
    public boolean addAssignment(String assignmentName, double weight) {
        ArrayList<Integer> scores = new ArrayList<>();

        for (Student student : registeredStudents) {
            scores.add(null);
        }

        Assignment assignment = new Assignment();
        assignment.setAssignmentId(String.format("%02d", Assignment.nextId++));
        assignment.setAssignmentName(assignmentName);
        assignment.setWeight(weight);
        assignment.setScores(scores);
        assignments.add(assignment);

        return true;
    }

    /**
     * Generates random scores for each assignment and student and calculates the final score for each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] finalScores = calcStudentsAverages();
        for (int i = 0; i < registeredStudents.size(); i++) {
            this.finalScores.set(i, finalScores[i]);
        }
    }

    /**
     * Displays the scores of a course in a table, with the assignment averages and student weighted average
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);
        System.out.printf("%21s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("\n%8s%-13s", "", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf("%15d", assignment.getScores().get(i));
            }
            System.out.printf("%15d", finalScores.get(i));
        }

        System.out.printf("\n%8s%-13s", "", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", (int) assignment.calcAssignmentAvg());
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName=" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName=" + department.getDepartmentName() + '\'' +
                ", assignments=" + assignments +
                ", students=[" +
                '}';

        for (Student student : registeredStudents) {
            message += "studentId='" + student.getStudentId() + '\'' +
                    "studentName='" + student.getStudentName() + '\'' +
                    "departmentName='" + student.getDepartment().getDepartmentName() + '\'';
        }

        message += ']';

        message += ", isAssignmentWeightValid : " + isAssignmentWeightValid();

        return message;
    }
}
