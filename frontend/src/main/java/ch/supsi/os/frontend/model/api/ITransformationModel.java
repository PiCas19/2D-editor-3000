package ch.supsi.os.frontend.model.api;

import ch.supsi.os.frontend.model.observer.TransformationObserver;

/**
 * Interface for managing transformations in the application.
 *
 * <p>This interface provides methods for handling transformation-related data, including
 * observing changes to the transformation list and loading the list of available transformations.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface ITransformationModel {

    /**
     * Registers an observer to monitor changes related to transformations.
     *
     * @param observer the {@link TransformationObserver} to register.
     */
    void addObserver(TransformationObserver observer);

    /**
     * Loads the list of available transformations.
     *
     * <p>This method is typically used to initialize or refresh the transformation list
     * displayed to the user.</p>
     */
    void loadTransformationList();
}
