package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<String, String>> {
    Integer sizeof;
    Map<String, BaseSchema<String>> schemas;

    public MapSchema required() {
        required = true;
        return this;
    }

    public MapSchema sizeof(int size) {
        sizeof = size;
        return this;
    }

    private boolean checkSizeof(Map<String,String> map) {
        return (sizeof == null)||map.size() == sizeof;
    }

    public MapSchema shape(Map<String, BaseSchema<String>> shape) {
        schemas = shape;
        return this;
    }

    private boolean checkShape(Map<String,String> map) {
        if (schemas == null) {
            return true;
        }

        for (Map.Entry<String, BaseSchema<String>> e : schemas.entrySet()) {
            var val = map.get(e.getKey());
            var schema = e.getValue();

            if (!schema.isValid(val)) {
                return false;
            }
        }

        return true;
    }

    @Override
    protected boolean check(Map<String,String> map) {
        return checkSizeof(map) && checkShape(map);
    }
}
