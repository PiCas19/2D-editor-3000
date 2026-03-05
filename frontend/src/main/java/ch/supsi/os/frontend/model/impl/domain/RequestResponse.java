package ch.supsi.os.frontend.model.impl.domain;

/**
 * Represents a response to a request, encapsulating a success status and optional arguments.
 *
 * <p>This class is immutable and provides information about whether the request was successful
 * and any additional arguments related to the request's outcome.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class RequestResponse {

    private final boolean success;
    private final String args;

    /**
     * Constructs a new {@code RequestResponse} with the specified success status and arguments.
     *
     * @param success a boolean indicating whether the request was successful.
     * @param args a string containing additional information or arguments related to the request's outcome.
     *             Can be {@code null} if no additional arguments are provided.
     */
    public RequestResponse(boolean success, String args) {
        this.success = success;
        this.args = args;
    }

    /**
     * Indicates whether the request was successful.
     *
     * @return {@code true} if the request was successful, {@code false} otherwise.
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Gets the additional arguments related to the request's outcome.
     *
     * @return a string containing the additional arguments, or {@code null} if no arguments were provided.
     */
    public String getArgs() {
        return args;
    }

}
