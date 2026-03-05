package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.service.domain.AboutInfo;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.wrapper.ResourceBundleAdapter;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.domain.wrapper.WriterList;

/**
 * Service interface for serializing various domain objects into JSON or other formats.
 * <p>
 * This interface defines methods for converting different types of objects, such as images,
 * transformations, writers, request responses, and application metadata, into their serialized
 * string representations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ISerializerService {

    /**
     * Serializes an {@link Image} object into a string.
     *
     * @param image the {@link Image} object to serialize
     * @return the serialized string representation of the image
     */
    String serialize(Image image);

    /**
     * Serializes a {@link TransformationList} object into a string.
     *
     * @param transformations the {@link TransformationList} object to serialize
     * @return the serialized string representation of the transformation list
     */
    String serialize(TransformationList transformations);

    /**
     * Serializes a {@link WriterList} object into a string.
     *
     * @param writers the {@link WriterList} object to serialize
     * @return the serialized string representation of the writer list
     */
    String serialize(WriterList writers);

    /**
     * Serializes a {@link RequestResponse} object into a string.
     *
     * @param requestResponse the {@link RequestResponse} object to serialize
     * @return the serialized string representation of the request response
     */
    String serialize(RequestResponse requestResponse);

    /**
     * Serializes an {@link AboutInfo} object into a string.
     *
     * @param aboutInfo the {@link AboutInfo} object to serialize
     * @return the serialized string representation of the aboutinfo
     */
    String serialize(AboutInfo aboutInfo);

    /**
     * Serializes a {@link ResourceBundleAdapter} object into a string.
     *
     * @param availableLanguageTags the {@link ResourceBundleAdapter} object to serialize
     * @return the serialized string representation of the available language tags
     */
    String serialize(ResourceBundleAdapter availableLanguageTags);
}
