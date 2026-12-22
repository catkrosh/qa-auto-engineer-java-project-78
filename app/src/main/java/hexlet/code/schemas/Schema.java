package hexlet.code.schemas;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

public abstract class Schema<T extends Schema<T, R>, R> implements BaseSchema<R> {
    HashMap<String, Predicate<R>> rules = new HashMap<String, Predicate<R>>();

    @SuppressWarnings("unchecked")
    public T addRule(String name, Predicate<R> predicate) {
        rules.put(name, predicate);
        return (T) this;
    }

    protected boolean isEmpty(R object) {
        return object == null;
    }

    public T required() {
        return addRule("required", value -> !isEmpty(value));
    }

    public boolean isValid(R object) {
        var required = rules.get("required");
        if (required != null && !required.test(object)) {
            return false;
        }

        for (Map.Entry<String, Predicate<R>> rule : rules.entrySet()) {
            if (rule.getKey().equals("required")) continue;
            if (isEmpty(object)) continue;
            if (!rule.getValue().test(object)) return false;
        }

        return true;
    }
}
