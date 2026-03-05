package ch.supsi.os.frontend.model.api;

/**
 * Interface representing the persistence model for handling save operations.
 *
 * <p>This interface defines methods for saving the current state of the application
 * and for saving it under a new location or name.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IPersistenceModel {

    /**
     * Saves the current state of the application to the default location.
     *
     * @return a {@code String} containing the result of the save operation,
     *         such as a success or error message.
     */
    String save();

    /**
     * Saves the current state of the application to a user-specified location or under a new name.
     *
     * @return a {@code String} containing the result of the save-as operation,
     *         such as a success or error message.
     */
    String saveAs();
}
