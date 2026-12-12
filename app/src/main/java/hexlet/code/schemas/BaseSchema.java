package hexlet.code.schemas;

abstract public class BaseSchema<T> {

    protected Boolean required;

    abstract protected boolean check(T object);

    public boolean isValid(T object) {
        if (required == null) {
            return (object == null) || check(object);
        } else {
            return (object != null) && check(object);
        }
    }
}
