import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void testRegisterCourse_normal() {
        Student student = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        boolean expected = true;
        boolean result = student.registerCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse_alreadyRegistered() {
        Student student = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        boolean expected = false;
        student.registerCourse(course);
        boolean result = student.registerCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_normal() {
        Student student = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        student.registerCourse(course);
        boolean expected = true;
        boolean result = student.dropCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_notInCourse() {
        Student student = new Student("Name name", null, null, null);
        Department department = new Department("Name name");
        Course course = new Course("Name name", 0, department);
        boolean expected = false;
        boolean result = student.dropCourse(course);
        Assertions.assertEquals(expected, result);
    }
}
