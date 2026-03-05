package ch.supsi.os.backend.repository.api;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import ch.supsi.os.backend.service.impl.transformation.TransformationStrategy;

import java.util.List;

/**
 * Repository interface for managing image transformations.
 * <p>
 * This interface defines methods for loading, creating, and retrieving image transformation strategies
 * and metadata about available transformations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ITransformationFactory {

    /**
     * Loads all available transformations into the factory.
     */
    void loadTransformations();

    /**
     * Creates a transformation strategy based on the given transformation name.
     *
     * @param name the name of the transformation
     * @return a {@link TransformationStrategy} object for the specified transformation
     * @throws RepositoryException if the transformation strategy cannot be created
     */
    Transformation createStrategy(String name) throws RepositoryException;

    /**
     * Retrieves a list of all available transformations.
     *
     * @return a {@link List} of {@link Transformation} objects representing available transformations
     */
    List<Transformation> getAvailableTransformations();

    /**
     * Retrieves a specific transformation by its name.
     *
     * @param name the name of the transformation
     * @return the {@link Transformation} object corresponding to the specified name
     */
    Transformation get(String name);
}
