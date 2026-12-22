package hexlet.code.schemas;

public class NumberSchema extends Schema<NumberSchema, Integer> {
    private Boolean positive;
    private Integer min;
    private Integer max;

    public NumberSchema positive() {
        return addRule("positive", value -> value > 0);
    }

    public NumberSchema range(int minimum, int maximum) {
        return addRule("range", value -> minimum <= value && value <= maximum);
    }
}
