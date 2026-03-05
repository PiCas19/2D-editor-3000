package ch.supsi.os.frontend.model.api;

import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.PipelineObserver;

import java.util.List;

/**
 * Interface for managing the pipeline model in the application.
 *
 * <p>This interface allows for the manipulation of image transformation pipelines, including
 * adding transformations, executing the pipeline, and notifying observers of pipeline-related events.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IPipelineModel {

    /**
     * Adds a transformation to the pipeline.
     *
     * @param transformationKey the key representing the transformation to add.
     */
    void addTransformation(String transformationKey);

    /**
     * Clears all transformations from the pipeline.
     */
    void clearPipeline();

    /**
     * Executes the pipeline of transformations.
     *
     * @return a {@code String} containing the result of the execution, such as
     *         success or error messages.
     */
    String executePipeline();

    /**
     * Adds an observer to monitor pipeline-related events.
     *
     * @param observer the {@link PipelineObserver} to add.
     */
    void addObserver(PipelineObserver observer);

    /**
     * Notifies all registered observers of a specific event.
     *
     * @param IEvent the event to notify observers about.
     */
    void notifyObservers(IEvent IEvent);

    /**
     * Notifies observers that the pipeline has been cleared.
     */
    void notifyPipelineCleaning();

    /**
     * Notifies observers of the execution of the pipeline, including the list of
     * transformations applied.
     *
     * @param transformationList the list of {@link Transformation} objects applied during execution.
     */
    void notifyPipelineExecution(List<Transformation> transformationList);

    /**
     * Notifies observers of a new transformation added to the pipeline.
     *
     * @param transformationKey the key representing the newly added transformation.
     */
    void notifyNewTransformation(String transformationKey);
}
