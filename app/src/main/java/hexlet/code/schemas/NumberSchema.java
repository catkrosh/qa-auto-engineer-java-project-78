package hexlet.code.schemas;

import java.util.List;

public class NumberSchema extends BaseSchema<NumberSchema, Integer> {
    private Boolean positive;
    private Integer min;
    private Integer max;

    public NumberSchema positive() {
        rules.put("positive", true);
        return this;
    }

    private boolean isPositive(Integer n) {
        return (n == null)||(n > 0);
    }

    public NumberSchema range(int minimum, int maximum) {
        rules.put("range", List.of(minimum, maximum));
        return this;
    }

    private boolean isRange( Integer n, List<Integer> range) {
        return (n == null)||(range.get(0) <= n && n <= range.get(1));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected boolean check(String name, Object rule, Object object) {
        if(name.equals("range")) {
            return isRange((Integer) object, (List<Integer>) rule);
        } else if (name.equals("positive")) {
            return isPositive((Integer) object);
        } else {
            return super.check(name, rule, object);
        }
    }
}
