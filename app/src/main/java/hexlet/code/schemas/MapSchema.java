package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends Schema<MapSchema, Map<String, String>> {

    private boolean isSizeof(Map<String, String> map, Integer sizeof) {
        return (map == null) || map.size() == sizeof;
    }

    public MapSchema sizeof(int size) {
        return addRule("sizeof", value -> value.size() == size);
    }

    private boolean isShape(Map<String, String> map, Map<String, BaseSchema<String>> shape) {
        if (shape == null) {
            return true;
        }

        for (Map.Entry<String, BaseSchema<String>> e : shape.entrySet()) {
            var val = map.get(e.getKey());
            var schema = e.getValue();

            if (!schema.isValid(val)) {
                return false;
            }
        }

        return true;
    }

    public MapSchema shape(Map<String, BaseSchema<String>> shape) {
        return addRule("shape", value -> isShape(value, shape));
    }
}
