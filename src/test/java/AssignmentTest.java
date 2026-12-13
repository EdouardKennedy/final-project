import org.example.Assignment;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class AssignmentTest {
    @Test
    void testCalcAssignmentAvg_normal1() {
        Integer[] nums = {80, 90, 100};
        ArrayList<Integer> numss = new ArrayList<>(Arrays.asList(nums));
        Assignment assignment = new Assignment(null, 0, numss);
        double expected = 90;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_normal2() {
        Integer[] nums = {80, 90, 100, 60, 20};
        ArrayList<Integer> numss = new ArrayList<>(Arrays.asList(nums));
        Assignment assignment = new Assignment(null, 0, numss);
        double expected = 70;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_allZeros() {
        Integer[] nums = {0, 0, 0, 0};
        ArrayList<Integer> numss = new ArrayList<>(Arrays.asList(nums));
        Assignment assignment = new Assignment(null, 0, numss);
        double expected = 0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_onlyOneScore() {
        Integer[] nums = {79};
        ArrayList<Integer> numss = new ArrayList<>(Arrays.asList(nums));
        Assignment assignment = new Assignment(null, 0, numss);
        double expected = 79;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }
}
