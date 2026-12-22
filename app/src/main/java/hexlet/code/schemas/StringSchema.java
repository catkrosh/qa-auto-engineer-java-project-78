package hexlet.code.schemas;

import java.util.Objects;

public class StringSchema extends Schema<StringSchema, String> {

    public StringSchema minLength(int min_length) {
        return addRule("minlength", value -> value.length() >= min_length);
    }

    public StringSchema contains(String string) {
        return addRule("contains", value -> value.contains(string));
    }

    @Override
    protected boolean isEmpty(String value) {
        return Objects.isNull(value) || value.isEmpty();
    }
}
