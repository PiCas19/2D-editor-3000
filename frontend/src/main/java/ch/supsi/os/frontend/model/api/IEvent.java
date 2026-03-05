package ch.supsi.os.frontend.model.api;

/**
 * Interface representing an event within the application.
 * Events encapsulate a name and optional arguments, providing a standard
 * structure for event-based communication.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IEvent {

    /**
     * Retrieves the name of the event.
     *
     * @return the name of the event as a {@link String}.
     */
    String getName();

    /**
     * Retrieves the arguments associated with the event.
     *
     * @return the arguments of the event as a {@link String}.
     */
    String getArgs();
}
