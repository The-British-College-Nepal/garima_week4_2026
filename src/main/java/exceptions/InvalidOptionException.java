package exceptions;

/**
 * Custom checked exception thrown when an invalid menu choice is submitted.
 *
 * @author Garima Shrestha
 */
public class InvalidOptionException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Default constructor.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructor with an error message.
     *
     * @param message description of why the option was invalid
     */
    public InvalidOptionException(String message) {
        super(message);
    }

    /**
     * Constructor with an error message and a cause.
     *
     * @param message description of the error
     * @param cause underlying cause of the exception
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}