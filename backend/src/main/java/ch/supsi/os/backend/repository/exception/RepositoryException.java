package ch.supsi.os.backend.repository.exception;

/**
 * Custom exception for handling repository-related errors.
 * <p>
 * This exception is used to indicate issues that occur in repository operations,
 * such as loading or saving data, and supports optional nested exceptions.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class RepositoryException extends Exception {

    /**
     * Constructs a new {@code RepositoryException} with the specified detail message.
     *
     * @param message the detail message explaining the cause of the exception
     */
    public RepositoryException(String message) {
        super(message);
    }

    /**
     * Constructs a new {@code RepositoryException} with the specified detail message and cause.
     *
     * @param message the detail message explaining the cause of the exception
     * @param cause   the underlying cause of the exception
     */
    public RepositoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
