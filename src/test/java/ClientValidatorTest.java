import com.computec.computerstore.util.validator.ClientValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClientValidatorTest {

    @Test
    void testValidateRut() {
        // Valid RUTs
        assertTrue(ClientValidator.validateRut("12345678-9"));
        assertTrue(ClientValidator.validateRut("1234567-K"));
        assertTrue(ClientValidator.validateRut("12345678-k"));

        // Invalid RUTs
        assertFalse(ClientValidator.validateRut("123456789")); // missing dash
        assertFalse(ClientValidator.validateRut("1234-5"));     // too short
        assertFalse(ClientValidator.validateRut("abcdefg-h"));  // letters in number part
        assertFalse(ClientValidator.validateRut(null));
        assertFalse(ClientValidator.validateRut(""));
    }

    @Test
    void testValidateNotEmpty() {
        assertTrue(ClientValidator.validateNotEmpty("Hello"));
        assertTrue(ClientValidator.validateNotEmpty("  text  "));

        assertFalse(ClientValidator.validateNotEmpty(null));
        assertFalse(ClientValidator.validateNotEmpty(""));
        assertFalse(ClientValidator.validateNotEmpty("   "));
    }

    @Test
    void testValidateEmail() {
        // Valid emails
        assertTrue(ClientValidator.validateEmail("test@example.com"));
        assertTrue(ClientValidator.validateEmail("TEST@EXAMPLE.COM"));
        assertTrue(ClientValidator.validateEmail("user.name+tag@example.co.uk"));

        // Invalid emails
        assertFalse(ClientValidator.validateEmail("plainaddress"));
        assertFalse(ClientValidator.validateEmail("user@.com"));
        assertFalse(ClientValidator.validateEmail("@example.com"));
        assertFalse(ClientValidator.validateEmail(null));
        assertFalse(ClientValidator.validateEmail(""));
    }

    @Test
    void testValidatePhone() {
        // Valid phones
        assertTrue(ClientValidator.validatePhone("+1234567890"));
        assertTrue(ClientValidator.validatePhone("+1"));

        // Invalid phones
        assertFalse(ClientValidator.validatePhone("1234567890")); // missing +
        assertFalse(ClientValidator.validatePhone("+abc123"));
        assertFalse(ClientValidator.validatePhone(null));
        assertFalse(ClientValidator.validatePhone(""));
        assertFalse(ClientValidator.validatePhone("   "));
    }
}
