package ch.supsi.os.frontend.model.api;

import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface for an event listener that attempts to handle events dispatched by an {@link IEventDispatcher}.
 *
 * <p>Each listener implements the {@code tryToHandleEvent} method to process incoming events.
 * If the event cannot be processed, the implementation can handle the failure accordingly.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IEventListener {

    /**
     * Attempts to handle the given event.
     *
     * @param event the event to handle, an instance of {@link IEvent}.
     * @throws JsonProcessingException if an error occurs while processing the event.
     */
    void tryToHandleEvent(IEvent event) throws JsonProcessingException;
}
