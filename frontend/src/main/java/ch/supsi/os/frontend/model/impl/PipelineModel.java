package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.PipelineController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IPipelineModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.PipelineObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link IPipelineModel} interface, managing the pipeline of transformations.
 *
 * <p>This class interacts with the backend {@link PipelineController} to perform operations
 * on the transformation pipeline, such as adding transformations, clearing the pipeline, and executing it.
 * It also manages a list of {@link PipelineObserver}s to notify them of pipeline updates.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PipelineModel implements IPipelineModel {

    private final List<PipelineObserver> observers;
    private final PipelineController backendController;

    /**
     * Constructs a {@code PipelineModel} with the specified backend controller.
     *
     * @param backendController the controller responsible for managing the transformation pipeline in the backend.
     */
    @Inject
    public PipelineModel(PipelineController backendController) {
        this.backendController = backendController;
        observers = new ArrayList<>();
    }

    /**
     * Adds a transformation to the pipeline.
     *
     * <p>The transformation is identified by its key, which is passed to the backend.
     * Observers are notified about the new transformation.</p>
     *
     * @param transformationKey the key identifying the transformation to be added.
     */
    @Override
    public void addTransformation(String transformationKey) {
        backendController.addTransformation(transformationKey);
        notifyNewTransformation(transformationKey);
    }

    /**
     * Clears all transformations from the pipeline.
     *
     * <p>The backend is notified to clear the pipeline, and observers are informed about the pipeline being cleared.</p>
     */
    @Override
    public void clearPipeline() {
        backendController.clearPipeline();
        notifyPipelineCleaning();
    }

    /**
     * Executes the pipeline and applies all transformations in order.
     *
     * @return a string response from the backend indicating the result of the execution.
     */
    @Override
    public String executePipeline() {
        return backendController.executePipeline();
    }

    /**
     * Adds an observer to the list of pipeline observers.
     *
     * @param observer the observer to be added.
     */
    @Override
    public void addObserver(PipelineObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Notifies all registered observers with the specified event.
     *
     * @param IEvent the event to notify the observers about.
     */
    @Override
    public void notifyObservers(IEvent IEvent) {
        for (PipelineObserver observer : observers) {
            observer.onPipelineUpdate(IEvent);
        }
    }

    /**
     * Notifies observers that the pipeline has been cleared.
     */
    @Override
    public void notifyPipelineCleaning() {
        IEvent cleaningIEvent = new Event("pipeline_cleared");
        notifyObservers(cleaningIEvent);
    }

    /**
     * Notifies observers that the pipeline has been executed.
     *
     * @param transformationList the list of transformations that were executed.
     */
    @Override
    public void notifyPipelineExecution(List<Transformation> transformationList) {
        StringBuilder str = new StringBuilder();
        for (Transformation transformation : transformationList) {
            str.append(transformation.getTranslationKey()).append(" ");
        }
        IEvent pipelineExecutedEvent = new Event("pipeline_executed", str.toString());
        notifyObservers(pipelineExecutedEvent);
    }

    /**
     * Notifies observers that a new transformation has been added to the pipeline.
     *
     * @param transformationKey the key of the transformation that was added.
     */
    @Override
    public void notifyNewTransformation(String transformationKey) {
        IEvent newTransformationIEvent = new Event("transformation_added", transformationKey);
        notifyObservers(newTransformationIEvent);
    }
}
