package ch.supsi.os.backend.application;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.IPipelineService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.exception.ServiceException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Controller for managing the image processing pipeline.
 * <p>
 * This class interacts with {@link IPipelineService} for handling transformations,
 * {@link ISerializerService} for serializing responses, and {@link IImageService} for image-related operations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PipelineController {

    /**
     * Service for managing the transformation pipeline.
     */
    private final IPipelineService pipelineService;

    /**
     * Service for serializing responses.
     */
    private final ISerializerService serializerService;

    /**
     * Service for managing image operations.
     */
    private final IImageService imageService;

    /**
     * Service used for translating messages.
     */
    private final ITranslationService translationService;

    /**
     * Constructor for dependency injection.
     *
     * @param pipelineService    the service for handling pipeline operations
     * @param serializerService  the service for serializing responses
     * @param imageService       the service for managing image-related operations
     * @param translationService the service for managing image-related operations
     */
    @Inject
    public PipelineController(IPipelineService pipelineService, ISerializerService serializerService, IImageService imageService, ITranslationService translationService) {
        this.pipelineService = pipelineService;
        this.serializerService = serializerService;
        this.imageService = imageService;
        this.translationService = translationService;
    }

    /**
     * Adds a transformation to the pipeline by its key.
     *
     * @param transformationKey the key of the transformation to be added
     */
    public void addTransformation(String transformationKey) {
        try {
            pipelineService.addTransformation(transformationKey);
        } catch (RepositoryException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Clears all transformations from the pipeline.
     */
    public void clearPipeline() {
        pipelineService.clear();
    }

    /**
     * Executes the current pipeline on the loaded image.
     *
     * @return a serialized {@link RequestResponse} containing the list of applied transformations if successful,
     * or an error message if an exception occurs
     */
    public String executePipeline() {
        RequestResponse requestResponse;
        try {
            if (!imageService.imageExists()) {
                throw new ServiceException(translationService.translate("NoImageLoaded"));
            }
            if (pipelineService.getCurrentPipeline().isEmpty()) {
                throw new ServiceException(translationService.translate("NoTransformationsInPipeline"));
            }
            List<Transformation> transformationsApplied = pipelineService.execute(imageService.get());
            TransformationList transformationList = new TransformationList(transformationsApplied);
            String args = serializerService.serialize(transformationList);
            requestResponse = RequestResponse.success(args);
            return serializerService.serialize(requestResponse);
        } catch (ServiceException e) {
            requestResponse = RequestResponse.error(e.getMessage());
            return serializerService.serialize(requestResponse);
        }
    }
}
