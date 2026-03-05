package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pipeline;
import ch.supsi.os.backend.service.exception.ServiceException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;

import java.util.List;

/**
 * Service interface for managing and executing image processing pipelines.
 * <p>
 * This interface defines methods for adding transformations to a pipeline, executing the pipeline,
 * clearing it, and retrieving the current pipeline configuration.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IPipelineService {

    /**
     * Adds a transformation to the current pipeline by its name.
     *
     * @param transformationName the name of the transformation to add
     * @throws RepositoryException if the transformation cannot be found or loaded
     */
    void addTransformation(String transformationName) throws RepositoryException;

    /**
     * Executes the current pipeline of transformations on the given image.
     *
     * @param image the {@link Image} object to process
     * @return a {@link List} of {@link Transformation} objects that were successfully applied
     * @throws ServiceException if an error occurs during the execution of the pipeline
     */
    List<Transformation> execute(Image image) throws ServiceException;

    /**
     * Clears all transformations from the current pipeline.
     */
    void clear();

    /**
     * Retrieves the current pipeline configuration.
     *
     * @return the {@link Pipeline} object representing the current pipeline
     */
    Pipeline getCurrentPipeline();
}
