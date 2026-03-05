package ch.supsi.os.frontend.model.api;

import ch.supsi.os.frontend.model.observer.ImageObserver;

/**
 * Interface representing the model for handling image-related operations and managing observers.
 *
 * <p>This interface provides methods to load images, notify registered observers of changes,
 * and manage the observer list by adding new observers.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IImageModel {

    /**
     * Notifies all registered observers about changes to the image.
     */
    void notifyObservers();

    /**
     * Loads an image from the specified file path.
     *
     * @param path the file path of the image to load.
     * @return a {@code String} containing the result of the load operation,
     *         such as a success or error message.
     */
    String loadImage(String path);

    /**
     * Adds an observer to the list of observers.
     *
     * @param observer an implementation of {@link ImageObserver} to be notified of image changes.
     */
    void addObserver(ImageObserver observer);
}
