package ch.supsi.os.frontend.model.observer;

import ch.supsi.os.frontend.model.api.IEvent;

/**
 * Interface for observing updates to the pipeline.
 *
 * <p>Implementers of this interface are notified whenever there is a event
 * or update related to the pipeline, encapsulated in an {@link IEvent} object.
 * managed events: pipeline_executed, pipeline_failed, pipeline_cleared</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface PipelineObserver {

    /**
     * Called when an event occurs in the pipeline.
     *
     * @param IEvent the {@link IEvent} representing the pipeline update.
     */
    void onPipelineUpdate(IEvent IEvent);
}
