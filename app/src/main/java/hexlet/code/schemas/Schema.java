package hexlet.code.schemas;

import java.util.HashMap;

abstract public class Schema {
    public enum Parameters {
        REQUIRED,
        MIN_LENGTH,
        CONTAINS
    };

    HashMap<Parameters, Object> parameters = new HashMap<>();

    @SuppressWarnings("unchecked")
    public <V> V get(Parameters parameter) {
        return (V) parameters.get(parameter);
    }

    @SuppressWarnings("unchecked")
    protected <V> V put(Parameters parameter, Object val) {
        parameters.put(parameter, val);

        return (V) this;
    }

    public Schema required() {
        return put(Parameters.REQUIRED, true);
    }

    protected boolean checkRequired(Object object) {
        Boolean required = get(Parameters.REQUIRED);

        return (required == null)||(object != null);
    }

    abstract public boolean isValid(Object object);
}
