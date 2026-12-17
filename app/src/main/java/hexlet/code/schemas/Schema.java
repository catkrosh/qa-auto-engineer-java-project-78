package hexlet.code.schemas;

import java.util.HashMap;
import java.util.Map;

public abstract class Schema<T extends Schema<T, R>, R> implements BaseSchema<R> {
    HashMap<String, Object> rules = new HashMap<String, Object>();

    protected Boolean required;

    @SuppressWarnings("unchecked")
    public T required() {
        rules.put("required", true);
        return (T) this;
    }

    protected boolean check(String name, Object rule, Object object) {
        if (name.equals("required")) {
            return (object != null);
        }

        throw new RuntimeException("Unknown rule " + name);
    }

    public boolean isValid(R object) {
        for (Map.Entry<String, Object> rule : rules.entrySet()) {
            if (!check(rule.getKey(), rule.getValue(), object)) return false;
        }

        return true;
    }
}
