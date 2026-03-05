package ch.supsi.os.backend.application;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Controller for managing image transformations.
 * <p>
 * This class interacts with {@link ITransformationFactory} to retrieve available transformations
 * and uses {@link ISerializerService} to serialize the response.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TransformationController {

    /**
     * Factory for retrieving available transformations.
     */
    private final ITransformationFactory transformationFactory;

    /**
     * Service for serializing responses.
     */
    private final ISerializerService serializerService;

    /**
     * Constructor for dependency injection.
     *
     * @param transformationFactory the factory for retrieving transformations
     * @param serializerService     the service for serializing responses
     */
    @Inject
    public TransformationController(ITransformationFactory transformationFactory, ISerializerService serializerService) {
        this.transformationFactory = transformationFactory;
        this.serializerService = serializerService;
    }

    /**
     * Retrieves the list of available transformations.
     *
     * @return a serialized {@link TransformationList} containing all available transformations
     */
    public String getAvailableTransformations() {
        List<Transformation> transformations = transformationFactory.getAvailableTransformations();
        TransformationList wrappedTransformations = new TransformationList(transformations);
        return serializerService.serialize(wrappedTransformations);
    }
}
