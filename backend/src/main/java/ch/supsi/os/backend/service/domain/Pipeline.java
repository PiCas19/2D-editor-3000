package ch.supsi.os.backend.service.domain;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import ch.supsi.os.backend.service.impl.transformation.TransformationStrategy;
import com.google.inject.Inject;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pipeline for managing and executing a sequence of image transformations.
 * <p>
 * This class allows transformations to be added, executed on an image, and cleared after execution.
 * It utilizes an {@link ITransformationFactory} to retrieve transformation metadata.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Pipeline {

    /**
     * The list of {@link Transformation} objects to be executed in the pipeline.
     */
    private final List<Transformation> transformations;

    /**
     * The {@link ITransformationFactory} used to retrieve transformation metadata.
     */
    private final ITransformationFactory transformationFactory;

    /**
     * Constructs a {@link Pipeline} with the specified transformation factory.
     *
     * @param transformationFactory the {@link ITransformationFactory} used to manage transformations
     */
    @Inject
    public Pipeline(ITransformationFactory transformationFactory) {
        this.transformationFactory = transformationFactory;
        transformations = new ArrayList<>();
    }

    /**
     * Adds a transformation strategy to the pipeline.
     *
     * @param transformation the {@link TransformationStrategy} to add
     */
    public void addTransformation(Transformation transformation) {
        transformations.add(transformation);
    }

    /**
     * Executes all transformations in the pipeline on the specified image.
     * <p>
     * Each transformation is applied sequentially, and the pipeline is cleared after execution.
     * The metadata of the transformations applied is returned.
     * </p>
     *
     * @param image the {@link Image} to transform
     * @return a {@link List} of {@link Transformation} objects representing the transformations applied
     */
    public List<Transformation> execute(Image image) {
        List<Transformation> transformationsApplied = new ArrayList<>();
        for (Transformation transformation : transformations) {
            transformation.execute(image);
            transformationsApplied.add(transformationFactory.get(transformation.getTranslationKey()));
        }
        transformations.clear();
        return transformationsApplied;
    }

    /**
     * Checks if the pipeline is empty.
     *
     * @return {@code true} if the pipeline has no transformations, {@code false} otherwise
     */
    public boolean isEmpty() {
        return transformations.isEmpty();
    }

    /**
     * Clears all transformations from the pipeline.
     */
    public void clear() {
        transformations.clear();
    }
}
