package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.service.domain.Image;

/**
 * Interface for defining a strategy for image transformations.
 * <p>
 * Implementations of this interface define specific transformation logic that
 * can be executed on an {@link Image}.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface TransformationStrategy {

    /**
     * Executes the transformation on the given image.
     *
     * @param image the {@link Image} to transform
     */
    void execute(Image image);

}
