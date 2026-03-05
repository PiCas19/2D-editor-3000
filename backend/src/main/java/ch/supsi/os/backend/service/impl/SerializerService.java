package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.domain.AboutInfo;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.wrapper.ResourceBundleAdapter;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.domain.wrapper.WriterList;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Implementation of the {@link ISerializerService} interface for object serialization.
 * <p>
 * This service uses an {@link ISerializerVisitor} to serialize various domain objects into a desired format.
 * The Visitor design pattern is applied to enable flexible and extensible serialization.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class SerializerService implements ISerializerService {

    /**
     * The visitor used to serialize objects.
     */
    private final ISerializerVisitor visitor;

    /**
     * Constructs a {@link SerializerService} with the specified visitor.
     *
     * @param visitor the {@link ISerializerVisitor} responsible for serialization
     */
    @Inject
    public SerializerService(ISerializerVisitor visitor) {
        this.visitor = visitor;
    }

    /**
     * Serializes an {@link Image} object.
     *
     * @param image the image to serialize
     * @return the serialized representation of the image
     */
    @Override
    public String serialize(Image image) {
        return image.accept(visitor);
    }

    /**
     * Serializes a {@link TransformationList} object.
     *
     * @param transformations the list of transformations to serialize
     * @return the serialized representation of the transformations
     */
    @Override
    public String serialize(TransformationList transformations) {
        return transformations.accept(visitor);
    }

    /**
     * Serializes a {@link WriterList} object.
     *
     * @param writers the list of writers to serialize
     * @return the serialized representation of the writers
     */
    @Override
    public String serialize(WriterList writers) {
        return writers.accept(visitor);
    }

    /**
     * Serializes a {@link RequestResponse} object.
     *
     * @param requestResponse the request response to serialize
     * @return the serialized representation of the request response
     */
    @Override
    public String serialize(RequestResponse requestResponse) {
        return requestResponse.accept(visitor);
    }

    /**
     * Serializes an {@link AboutInfo} object.
     *
     * @param aboutInfo the about information to serialize
     * @return the serialized representation of the about information
     */
    @Override
    public String serialize(AboutInfo aboutInfo) {
        return aboutInfo.accept(visitor);
    }

    /**
     * Serializes a {@link ResourceBundleAdapter} object.
     *
     * @param availableLanguageTags the resource bundle to serialize
     * @return the serialized representation of the resource bundle
     */
    @Override
    public String serialize(ResourceBundleAdapter availableLanguageTags) {
        return availableLanguageTags.accept(visitor);
    }
}
