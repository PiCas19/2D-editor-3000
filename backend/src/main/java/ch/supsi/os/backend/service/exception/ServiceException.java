package ch.supsi.os.backend.service.exception;

/**
 * Represents a custom exception for service layer errors.
 * <p>
 * This exception is used to encapsulate errors that occur in the service layer,
 * providing additional context or a root cause when necessary.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class ServiceException extends Exception {

    /**
     * Constructs a {@link ServiceException} with the specified error message.
     *
     * @param message the detail message describing the error
     */
    public ServiceException(String message) {
        super(message);
    }

    /**
     * Constructs a {@link ServiceException} with the specified error message and cause.
     *
     * @param message the detail message describing the error
     * @param cause   the root cause of the exception
     */
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
