package hexlet.code.schemas;

public class NumberSchema extends BaseSchema<Integer> {
    private Boolean positive;
    private Integer min;
    private Integer max;

    public NumberSchema required() {
        required = true;
        return this;
    }

    public NumberSchema positive() {
        positive = true;
        return this;
    }
    private boolean checkPositive(Integer n) {
        return (positive == null)||(n > 0);
    }

    public NumberSchema range(int minimum, int maximum) {
        min = minimum;
        max = maximum;
        return this;
    }

    private boolean checkRange(Integer n) {
        return (min == null)||(min <= n && n <= max);
    }

    @Override
    protected boolean check(Integer n) {
        return checkPositive(n) && checkRange(n);
    }
}
