package exceptions;

public class FileReadingError extends RuntimeException {
    public FileReadingError(String message) {
        super(message);
    }
}
