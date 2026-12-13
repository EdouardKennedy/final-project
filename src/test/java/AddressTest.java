import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void testIsPostalCodeValid_valid() {
        String input = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_validMixedCase() {
        String input = "a1K9l4";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_invalid() {
        String input = "9O5I0Q";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_invalidLength() {
        String input = "A1B2C3W9";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expected, result);
    }
}
