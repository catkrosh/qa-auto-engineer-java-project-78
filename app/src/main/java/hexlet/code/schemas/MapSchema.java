package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?,?> > {
    Integer sizeof;

    public MapSchema required() {
        required = true;
        return this;
    }

    public MapSchema sizeof(int size) {
        sizeof = size;
        return this;
    }

    private boolean checkSizeof(Map<?,?> map) {
        return (sizeof == null)||map.size() == sizeof;
    }

    @Override
    protected boolean check(Map<?,?> map) {
        return checkSizeof(map);
    }
}
