import org.example.Address;
import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void testIsDepartmentNameValid_valid() {
        String input = "Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_validHasSpace() {
        String input = "Computer Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_invalidHasDigits() {
        String input = "Computer Science 01";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_invalidHasSpecialCharacters() {
        String input = "Computer Science !@$#&^*%";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(expected, result);
    }
}

