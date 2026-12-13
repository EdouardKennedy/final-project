import org.example.Assignment;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    @Test
    void testIsAssignmentWeightValid_valid1() {
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        for (int i = 0; i < 5; i++) {
            course.addAssignment(String.format("assignment%d", i), 20);
        }
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_valid2() {
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        for (int i = 0; i < 10; i++) {
            course.addAssignment(String.format("assignment%d", i), 10);
        }
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_invalid1() {
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        for (int i = 0; i < 10; i++) {
            course.addAssignment(String.format("assignment%d", i), 20);
        }
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_invalid2() {
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        for (int i = 0; i < 5; i++) {
            course.addAssignment(String.format("assignment%d", i), 10);
        }
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_normal() {
        Student student = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        boolean expected = true;
        boolean result = course.registerStudent(student);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_alreadyInCourse() {
        Student student = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        course.registerStudent(student);
        boolean expected = false;
        boolean result = course.registerStudent(student);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcStudentAverage_normal1() {
        Student student1 = new Student("Name name", null, null, null);
        Student student2 = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        course.registerStudent(student1);
        course.registerStudent(student2);

        for (int i = 0; i < 5; i++) {
            course.addAssignment(String.format("assignment%d", i), 20);
        }
        for (Assignment assignment : course.getAssignments()) {
            for (int i = 0; i < course.getRegisteredStudents().size(); i++) {
                assignment.getScores().set(i, 80);
            }
        }

        int[] expected = {80, 80};
        int[] result = course.calcStudentsAverages();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentAverage_normal2() {
        Student student1 = new Student("Name name", null, null, null);
        Student student2 = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        course.registerStudent(student1);
        course.registerStudent(student2);

        for (int i = 0; i < 10; i++) {
            course.addAssignment(String.format("assignment%d", i), 10);
        }
        for (Assignment assignment : course.getAssignments()) {
            for (int i = 0; i < course.getRegisteredStudents().size(); i++) {
                assignment.getScores().set(i, 90);
            }
        }

        int[] expected = {90, 90};
        int[] result = course.calcStudentsAverages();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentAverage_onlyOneStudent() {
        Student student1 = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        course.registerStudent(student1);

        for (int i = 0; i < 5; i++) {
            course.addAssignment(String.format("assignment%d", i), 20);
        }
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().set(0, 80);
        }

        int[] expected = {80};
        int[] result = course.calcStudentsAverages();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentAverage_onlyOneAssignment() {
        Student student1 = new Student("Name name", null, null, null);
        Student student2 = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        course.registerStudent(student1);
        course.registerStudent(student2);

        course.addAssignment("assignment", 100);
        for (int i = 0; i < course.getRegisteredStudents().size(); i++) {
            course.getAssignments().getFirst().getScores().set(i, 70);
        }

        int[] expected = {70, 70};
        int[] result = course.calcStudentsAverages();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testAddAssignment_normal() {
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        boolean expected = true;
        boolean result = course.addAssignment("Assignment", 20);
        Assertions.assertEquals(expected, result);
    }
}
