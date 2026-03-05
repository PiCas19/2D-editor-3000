package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IPipelineService;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pipeline;
import ch.supsi.os.backend.service.exception.ServiceException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import ch.supsi.os.backend.service.impl.transformation.TransformationStrategy;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Implementation of the {@link IPipelineService} interface for managing image transformation pipelines.
 * <p>
 * This service handles the execution and management of a pipeline of transformations applied to an image.
 * It uses an {@link ITransformationFactory} to create and retrieve transformations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PipelineService implements IPipelineService {

    /**
     * The current {@link Pipeline} containing the transformations to be executed.
     */
    private Pipeline currentPipeline;

    /**
     * The factory used to create transformations.
     */
    private final ITransformationFactory factory;

    /**
     * Constructs a {@link PipelineService} with the specified factory and pipeline.
     *
     * @param factory  the {@link ITransformationFactory} for creating transformations
     * @param pipeline the {@link Pipeline} to manage
     */
    @Inject
    public PipelineService(ITransformationFactory factory, Pipeline pipeline) {
        this.factory = factory;
        this.currentPipeline = pipeline;
    }

    /**
     * Executes the current pipeline of transformations on the given image.
     *
     * @param image the {@link Image} to transform
     * @return a {@link List} of {@link Transformation} objects representing the transformations applied
     * @throws ServiceException if an error occurs during pipeline execution
     */
    @Override
    public List<Transformation> execute(Image image) throws ServiceException {
        return currentPipeline.execute(image);
    }

    /**
     * Clears all transformations from the current pipeline.
     */
    @Override
    public void clear() {
        currentPipeline.clear();
    }

    /**
     * Adds a transformation to the current pipeline by its name.
     * <p>
     * The transformation is created using the {@link ITransformationFactory}.
     * </p>
     *
     * @param transformationName the name of the transformation to add
     * @throws RepositoryException if the transformation cannot be created or retrieved
     */
    @Override
    public void addTransformation(String transformationName) throws RepositoryException {
        Transformation transformation = factory.createStrategy(transformationName);
        currentPipeline.addTransformation(transformation);
    }

    /**
     * Retrieves the current pipeline.
     *
     * @return the current {@link Pipeline}
     */
    @Override
    public Pipeline getCurrentPipeline() {
        return currentPipeline;
    }
}
