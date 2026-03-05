package ch.supsi.os.backend.service.domain;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;

/**
 * Represents a response object for a request, containing a success status and associated arguments.
 * <p>
 * This class provides static factory methods for creating success and error responses,
 * and implements the {@link Visitable} interface to support the Visitor design pattern for serialization.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class RequestResponse implements Visitable {

    /**
     * Indicates whether the request was successful.
     */
    private final boolean success;

    /**
     * The arguments or message associated with the response.
     */
    private final String args;

    /**
     * Creates a success response with the specified arguments.
     *
     * @param args the arguments associated with the success response
     * @return a {@link RequestResponse} indicating success
     */
    public static RequestResponse success(String args) {
        return new RequestResponse(true, args);
    }

    /**
     * Creates a success response with the specified arguments and path.
     *
     * @param args the arguments associated with the success response
     * @param path the additional path information
     * @return a {@link RequestResponse} indicating success
     */
    public static RequestResponse success(String args, String path) {
        return new RequestResponse(true, args + " " + path);
    }
    /**
     * Creates an error response with the specified error message.
     *
     * @param errorMessage the error message associated with the response
     * @return a {@link RequestResponse} indicating an error
     */
    public static RequestResponse error(String errorMessage) {
        return new RequestResponse(false, errorMessage);
    }

    /**
     * Constructs a {@link RequestResponse} with the specified success status and arguments.
     *
     * @param success indicates whether the request was successful
     * @param args    the arguments or message associated with the response
     */
    private RequestResponse(boolean success, String args) {
        this.success = success;
        this.args = args;
    }

    /**
     * Checks whether the request was successful.
     *
     * @return {@code true} if the request was successful, {@code false} otherwise
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Retrieves the arguments or message associated with the response.
     *
     * @return the arguments or message
     */
    public String getArgs() {
        return args;
    }

    /**
     * Accepts an {@link ISerializerVisitor} to process or serialize the {@link RequestResponse}.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     */
    @Override
    public String accept(ISerializerVisitor visitor) {
        return visitor.visit(this);
    }
}
