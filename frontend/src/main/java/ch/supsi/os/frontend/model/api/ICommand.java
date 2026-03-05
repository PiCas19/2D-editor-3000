package ch.supsi.os.frontend.model.api;

import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface representing a command that can be executed.
 * Commands implementing this interface encapsulate specific functionality
 * and can be executed, potentially throwing exceptions during processing.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface ICommand {

    /**
     * Executes the command. This method contains the logic that defines
     * the behavior of the command when invoked.
     *
     * @throws JsonProcessingException if there is an error processing JSON data during execution
     */
    void execute() throws JsonProcessingException;
}
