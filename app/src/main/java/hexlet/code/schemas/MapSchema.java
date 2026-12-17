package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<MapSchema, Map<String, String>> {

    public MapSchema sizeof(int size) {
        rules.put("sizeof", size);
        return this;
    }

    private boolean isSizeof(Map<String,String> map, Integer sizeof) {
        return (map == null)||map.size() == sizeof;
    }

    public MapSchema shape(Map<String, BaseSchema<?, String>> shape) {
        rules.put("shape", shape);
        return this;
    }

    private boolean isShape(Map<String,String> map, Map<String, BaseSchema<?, String>> shape) {
        if(shape == null) {
            return true;
        }

        for (Map.Entry<String, BaseSchema<?, String>> e : shape.entrySet()) {
            var val = map.get(e.getKey());
            var schema = e.getValue();

            if (!schema.isValid(val)) {
                return false;
            }
        }

        return true;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected boolean check(String name, Object rule, Object object) {
        if(name.equals("shape")) {
            return isShape((Map<String, String>) object, (Map<String, BaseSchema<?, String>>) rule);
        } else if(name.equals("sizeof")) {
            return isSizeof((Map<String, String>) object, (Integer) rule);
        } else {
            return super.check(name, rule, object);
        }
    }
}
