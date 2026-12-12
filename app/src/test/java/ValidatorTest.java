
import hexlet.code.Validator;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {

    @Test
    public void testStringSchema() {

        var validator = new Validator();

        {
            var schema = validator.string();

            assertTrue(schema.isValid(null));
            assertTrue(schema.isValid(""));
            assertTrue(schema.isValid("apple"));
            assertTrue(schema.isValid("apple orange"));
        }

        {
            var schema = validator.string();
            schema.required();

            assertFalse(schema.isValid(null));
            assertTrue(schema.isValid(""));
            assertTrue(schema.isValid("apple"));
            assertTrue(schema.isValid("apple orange"));
        }

        {
            var schema = validator.string();
            schema.required().minLength(1);

            assertFalse(schema.isValid(null));
            assertFalse(schema.isValid(""));
            assertTrue(schema.isValid("apple"));
            assertTrue(schema.isValid("apple orange"));
        }

        {
            var schema = validator.string();
            schema.required().minLength(1).contains("orange");

            assertFalse(schema.isValid(null));
            assertFalse(schema.isValid(""));
            assertFalse(schema.isValid("apple"));
            assertTrue(schema.isValid("apple orange"));
        }

    }

}
