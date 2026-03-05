package ch.supsi.os.frontend.view.api;

import ch.supsi.os.frontend.model.api.IEvent;

/**
 * The {@code IPipelineView} interface defines the method required for managing
 * updates to the pipeline view. It allows the view to react to events related
 * to the pipeline updates.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Handle updates to the pipeline view when a event occurs.
 *   events: pipeline_executed, pipeline_failed, transformation_added</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public interface IPipelineView {

    /**
     * Handles updates to the pipeline view when an event is triggered.
     *
     * @param IEvent the {@link IEvent} object containing details of the pipeline update
     */
    void onPipelineUpdate(IEvent IEvent);
}
