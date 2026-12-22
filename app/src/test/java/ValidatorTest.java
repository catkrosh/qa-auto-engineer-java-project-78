import static org.junit.jupiter.api.Assertions.*;

import hexlet.code.Validator;
import hexlet.code.schemas.BaseSchema;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ValidatorTest {

    @Test
    public void testStringSchema() {

        var validator = new Validator();

        {
            var schema = validator.string();

            assertTrue(schema.isValid(null));
            assertTrue(schema.isValid(""));
            assertTrue(schema.isValid("a"));
        }

        {
            var schema = validator.string();
            schema.required();

            assertFalse(schema.isValid(null));
            assertFalse(schema.isValid(""));
            assertTrue(schema.isValid("a"));
        }

        {
            var schema = validator.string();
            schema.required().minLength(2);

            assertFalse(schema.isValid("a"));
            assertTrue(schema.isValid("ab"));

            schema.minLength(3);
            assertFalse(schema.isValid("ab"));
            assertTrue(schema.isValid("abc"));
        }

        {
            var schema = validator.string();
            schema.required().contains("orange");

            assertFalse(schema.isValid("apple"));
            assertTrue(schema.isValid("apple orange"));

            schema.required().contains("apple");

            assertFalse(schema.isValid("orange"));
            assertTrue(schema.isValid("apple orange"));
        }

        {
            var schema = validator.string();
            schema.minLength(100).contains("orange");

            assertTrue(schema.isValid(null));
            assertTrue(schema.isValid(""));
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

    @ParameterizedTest
    @MethodSource("mapSchemaSource")
    public void MapSchemaShape(Map<String, String> human, boolean valid) {
        var v = new Validator();

        var schema = v.map();

        Map<String, BaseSchema<String>> schemas = new HashMap<>();

        schemas.put("firstName", v.string().required());
        schemas.put("lastName", v.string().required().minLength(2));

        schema.shape(schemas);

        assertEquals(schema.isValid(human), valid);
    }

    static Stream<Arguments> mapSchemaSource() {
        var v = new Validator();

        Map<String, String> human1 = new HashMap<>();
        human1.put("firstName", "John");
        human1.put("lastName", "Smith");

        Map<String, String> human2 = new HashMap<>();
        human2.put("firstName", "John");
        human2.put("lastName", null);

        Map<String, String> human3 = new HashMap<>();
        human3.put("firstName", "Anna");
        human3.put("lastName", "B");

        Map<String, String> human4 = new HashMap<>();
        human4.put("firstName", "Anna");

        return Stream.of(
                Arguments.of(human1, true),
                Arguments.of(human2, false),
                Arguments.of(human3, false),
                Arguments.of(human4, false));
    }

    @Test
    void shapeTest() {
        var v = new Validator();
        var schema = v.map();

        Map<String, BaseSchema<String>> schemas = new HashMap<>();
        schemas.put("name", v.string());
        schema.shape(schemas);

        assertTrue(schema.isValid(null)); // NullPointerException
    }
}
