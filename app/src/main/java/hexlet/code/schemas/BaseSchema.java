package hexlet.code.schemas;

public interface BaseSchema<R> {
    boolean isValid(R value);
}
