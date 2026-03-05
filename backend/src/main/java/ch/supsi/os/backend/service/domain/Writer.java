package ch.supsi.os.backend.service.domain;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;
import ch.supsi.os.backend.service.exception.ServiceException;

/**
 * Represents a writer configuration for saving images.
 * <p>
 * This class includes information about the writer's key, description, and the class path used
 * to dynamically load the writer's implementation. It implements the {@link Visitable} interface
 * to allow serialization using the Visitor design pattern.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Writer implements Visitable {

    /**
     * The unique key identifying the writer.
     */
    private String key;

    /**
     * A description of the writer.
     */
    private String description;

    /**
     * The fully qualified class path of the writer's implementation.
     */
    private String classPath;

    /**
     * Default constructor for {@link Writer}.
     */
    public Writer() {}

    /**
     * Retrieves the key of the writer.
     *
     * @return the key of the writer
     */
    public String getKey() {
        return key;
    }

    /**
     * Sets the key of the writer.
     *
     * @param key the unique key to set
     */
    public void setKey(String key) {
        this.key = key;
    }

    /**
     * Retrieves the description of the writer.
     *
     * @return the description of the writer
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the writer.
     *
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieves the class path of the writer's implementation.
     *
     * @return the class path of the writer
     */
    public String getClassPath() {
        return classPath;
    }

    /**
     * Sets the class path of the writer's implementation.
     *
     * @param classPath the class path to set
     */
    public void setClassPath(String classPath) {
        this.classPath = classPath;
    }

    /**
     * Accepts an {@link ISerializerVisitor} to process or serialize the {@link Writer}.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     * @throws ServiceException if an error occurs during serialization
     */
    @Override
    public String accept(ISerializerVisitor visitor) throws ServiceException {
        return visitor.visit(this);
    }
}
