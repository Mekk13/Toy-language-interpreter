package exceptions;

public class FileOpeningError extends RuntimeException {
    public FileOpeningError(String message) {
        super(message);
    }
}
