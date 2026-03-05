package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.service.domain.AboutInfo;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.impl.transformation.Transformation;

import java.util.List;
import java.util.ResourceBundle;

/**
 * Service interface for implementing the Visitor design pattern for serialization.
 * <p>
 * This interface defines methods to serialize various domain objects, supporting
 * a visitor-based approach to handle multiple types dynamically.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ISerializerVisitor {

    /**
     * Serializes an {@link Image} object into a string.
     *
     * @param image the {@link Image} object to serialize
     * @return the serialized string representation of the image
     */
    String visit(Image image);

    /**
     * Serializes a {@link Transformation} object into a string.
     *
     * @param transformation the {@link Transformation} object to serialize
     * @return the serialized string representation of the transformation
     */
    String visit(Transformation transformation);

    /**
     * Serializes a {@link Writer} object into a string.
     *
     * @param writer the {@link Writer} object to serialize
     * @return the serialized string representation of the writer
     */
    String visit(Writer writer);

    /**
     * Serializes a {@link List} of objects into a string.
     *
     * @param items the list of objects to serialize
     * @return the serialized string representation of the list
     */
    String visit(List<?> items);

    /**
     * Serializes a {@link RequestResponse} object into a string.
     *
     * @param requestResponse the {@link RequestResponse} object to serialize
     * @return the serialized string representation of the request response
     */
    String visit(RequestResponse requestResponse);

    /**
     * Serializes an {@link AboutInfo} object into a string.
     *
     * @param aboutInfo the {@link AboutInfo} object to serialize
     * @return the serialized string representation of the about info
     */
    String visit(AboutInfo aboutInfo);

    /**
     * Serializes a {@link ResourceBundle} object into a string.
     *
     * @param languageTagSet the {@link ResourceBundle} object to serialize
     * @return the serialized string representation of the resource bundle
     */
    String visit(ResourceBundle languageTagSet);
}
