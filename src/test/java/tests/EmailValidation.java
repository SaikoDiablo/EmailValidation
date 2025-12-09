package tests;

import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.*;

public class EmailValidation {

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9](?:[a-zA-Z0-9.-]*[a-zA-Z0-9])?\\.[a-zA-Z]{2,}$";

    private static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    @Test
    public void testValidEmailAddresses() {
        assertTrue(PATTERN.matcher("test@example.com").matches());
        assertTrue(PATTERN.matcher("test@stu.vistula.edu.pl").matches());
    }

    @Test
    public void testInvalidEmailAddresses() {
        assertFalse(PATTERN.matcher("test@examplecom").matches());
        assertFalse(PATTERN.matcher("test@vistula..pl").matches());
    }
}