package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.service.exception.ServiceException;

/**
 * Interface for implementing the Visitor design pattern.
 * <p>
 * This interface allows an object to accept a visitor implementing the {@link ISerializerVisitor} interface,
 * enabling custom serialization.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface Visitable {

    /**
     * Accepts a visitor and applies its operation to this object.
     *
     * @param visitor the {@link ISerializerVisitor} instance to apply
     * @return the result of the visitor's operation as a {@link String}
     * @throws ServiceException if an error occurs during the serialization;
     */
    String accept(ISerializerVisitor visitor) throws ServiceException;
}
