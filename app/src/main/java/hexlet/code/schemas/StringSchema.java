package hexlet.code.schemas;

public class StringSchema extends BaseSchema<String> {
    private Integer min_length;
    private String substring;

    public StringSchema required() {
	    required = true;
        return this;
    }

    private boolean checkRequired(String string) {
        return (required == null) || !string.isEmpty();
    }

    public StringSchema minLength(int length) {
	    min_length = length;
	    return this;
    }

    protected boolean checkMinLength(String string) {
        return (min_length == null)||(string.length() >= min_length);
    }

    public StringSchema contains(String string) {
	    substring = string;
	    return this;
    }

    protected boolean checkContains(String string) {
        return (substring == null)||(string.contains(substring));
    }

    @Override
    protected boolean check(String s) {
        return checkRequired(s) && checkMinLength(s) && checkContains(s);
    }
}
