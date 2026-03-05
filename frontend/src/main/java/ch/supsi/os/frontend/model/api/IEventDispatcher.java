package ch.supsi.os.frontend.model.api;

/**
 * Interface for an event dispatcher that manages event listeners and dispatches events to them.
 * This interface defines methods to register event listeners and to dispatch events to the registered listeners.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IEventDispatcher {

    /**
     * Registers a listener to the dispatcher. The listener will be notified
     * of any events dispatched through this dispatcher.
     *
     * @param listener the event listener to register, an instance of {@link IEventListener}.
     */
    void registerListener(IEventListener listener);

    /**
     * Dispatches an event to all registered listeners.
     *
     * @param event the event to dispatch, an instance of {@link IEvent}.
     */
    void dispatchEvent(IEvent event);
}
