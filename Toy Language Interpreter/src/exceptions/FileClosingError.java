package exceptions;

public class FileClosingError extends RuntimeException {
    public FileClosingError(String message) {
        super(message);
    }
}
