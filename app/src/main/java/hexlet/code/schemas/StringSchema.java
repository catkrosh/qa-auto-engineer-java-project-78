package hexlet.code.schemas;

public class StringSchema extends BaseSchema<StringSchema, String> {

    public StringSchema minLength(int min_length) {
        rules.put("minlength", min_length);
	    return this;
    }

    protected boolean isMinlength(String string, Integer min_length) {
        return (string == null)||string.isEmpty()||(string.length() >= min_length);
    }

    public StringSchema contains(String string) {
	    rules.put("contains", string);
	    return this;
    }

    protected boolean isContains(String string, String contains) {
        return (string == null)||string.isEmpty()||(string.contains(contains));
    }

    @Override
    protected boolean check(String name, Object rule, Object object) {
        return switch (name) {
            case "required" -> (object != null) && !((String) object).isEmpty();
            case "minlength" -> isMinlength((String) object, (Integer) rule);
            case "contains" -> isContains((String) object, (String) rule);
            default -> super.check(name, rule, object);
        };
    }
}
