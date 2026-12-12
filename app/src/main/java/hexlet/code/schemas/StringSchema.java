package hexlet.code.schemas;

public class StringSchema extends Schema {

    @Override
    public StringSchema required() {
        return put(Parameters.REQUIRED, true);
    }

    public StringSchema minLength(int length) {
        required();
        return put(Parameters.MIN_LENGTH, length);
    }

    protected boolean checkMinLength(String string) {
        Integer min_length = get(Parameters.MIN_LENGTH);

        return (min_length == null)||(string.length() >= min_length);
    }

    public StringSchema contains(String substring) {
        required();
        return (StringSchema) put(Parameters.CONTAINS, substring);
    }

    protected boolean checkContains(String string) {
        String substring = get(Parameters.CONTAINS);

        return (substring == null)||(string.contains(substring));
    }

    @Override
    public boolean isValid(Object object) {
        String val = (String) object;
        return checkRequired(object)
                && checkMinLength(val)
                && checkContains(val);
    }
}
