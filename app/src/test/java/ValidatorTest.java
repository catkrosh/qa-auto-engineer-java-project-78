
import hexlet.code.Validator;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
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

    @Test
    public void TestNumberSchema() {
        var validator = new Validator();

	var schema = validator.number();

        assertTrue(schema.isValid(5));

        assertTrue(schema.positive().isValid(null));

        schema.required();

        assertFalse(schema.isValid(null));
        assertTrue(schema.isValid(10));


        assertFalse(schema.isValid(-10));

        assertFalse(schema.isValid(0));

        schema.range(5, 10);

        assertTrue(schema.isValid(5));
        assertTrue(schema.isValid(10));
        assertFalse(schema.isValid(4));
        assertFalse(schema.isValid(11));

        schema.range(6, 9);

        assertFalse(schema.isValid(5));
        assertFalse(schema.isValid(10));
        assertTrue(schema.isValid(9));
    }

    @Test
    public void MapSchema() {
        var v = new Validator();

        var schema = v.map();

        assertTrue(schema.isValid(null));

        schema.required();

        assertFalse(schema.isValid(null));
        assertTrue(schema.isValid(new HashMap<>()));
        var data = new HashMap<String, String>();
        data.put("key1", "value1");
        assertTrue(schema.isValid(data));

        schema.sizeof(2);

        assertFalse(schema.isValid(data));
        data.put("key2", "value2");
        assertTrue(schema.isValid(data));
    }
}
