package ch.supsi.os.frontend.model.impl.domain;

import ch.supsi.os.frontend.model.api.IEvent;

/**
 * Represents an event in the application, implementing the {@code IEvent} interface.
 *
 * <p>Each event is associated with a command name and optional arguments.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class Event implements IEvent {
    private final String commandName;
    private final String args;

    /**
     * Constructs an {@code Event} object with the specified command name.
     *
     * @param commandName the name of the command associated with the event.
     */
    public Event(String commandName) {
        this.commandName = commandName;
        this.args = null;
    }

    /**
     * Constructs an {@code Event} object with the specified command name and arguments.
     *
     * @param commandName the name of the command associated with the event.
     * @param args        the arguments for the event, as a string.
     */
    public Event(String commandName, String args) {
        this.commandName = commandName;
        this.args = args;
    }

    /**
     * Gets the arguments associated with the event.
     *
     * @return the event arguments as a string, or {@code null} if no arguments are provided.
     */
    @Override
    public String getArgs() {
        return args;
    }

    /**
     * Gets the name of the command associated with the event.
     *
     * @return the command name.
     */
    @Override
    public String getName() {
        return commandName;
    }
}
