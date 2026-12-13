import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {
    @Test
    void testToTitleCase_twoWords() {
        String input = "hello world";
        String expected = "Hello World";
        String result = Util.toTitleCase(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_oneWords() {
        String input = "heLLO";
        String expected = "Hello";
        String result = Util.toTitleCase(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_threeWords() {
        String input = "heLLO WORLd aNd WORLD";
        String expected = "Hello World And World";
        String result = Util.toTitleCase(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_specialCharacters() {
        String input = "hello @($*@!(";
        String expected = "Hello @($*@!(";
        String result = Util.toTitleCase(input);
        Assertions.assertEquals(expected, result);
    }
}
