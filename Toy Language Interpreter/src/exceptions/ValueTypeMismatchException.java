package exceptions;

public class ValueTypeMismatchException extends RuntimeException {
    public ValueTypeMismatchException(String message) {
        super(message);
    }
}
