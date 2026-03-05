package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.exception.ServiceException;

import java.util.List;

/**
 * Service interface for managing image operations.
 * <p>
 * This interface defines methods for loading, saving, retrieving, and manipulating image data,
 * as well as retrieving information about available writers.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IImageService {

    /**
     * Loads an image from the specified file path.
     *
     * @param path the file path of the image to load
     * @throws ServiceException if an error occurs while loading the image
     */
    void load(String path) throws ServiceException;

    /**
     * Saves the current image to the specified file path in the specified format.
     *
     * @param format the format in which to save the image (e.g., "pbm", "pgm", "ppm")
     * @param path   the file path where the image will be saved
     * @throws ServiceException if an error occurs while saving the image
     */
    void save(String format, String path) throws ServiceException;

    /**
     * Saves the current image to its default path and format.
     *
     * @return the file path where the image was saved
     * @throws ServiceException if an error occurs while saving the image
     */
    String save() throws ServiceException;

    /**
     * Retrieves the current image.
     *
     * @return the {@link Image} object representing the current image
     */
    Image get();

    /**
     * Sets the current image.
     *
     * @param image the {@link Image} object to set as the current image
     */
    void set(Image image);

    /**
     * Checks whether an image is currently loaded.
     *
     * @return {@code true} if an image is loaded, {@code false} otherwise
     */
    boolean imageExists();

    /**
     * Retrieves a list of available writers for saving images.
     *
     * @return a {@link List} of {@link Writer} objects representing available writers
     */
    List<Writer> getAvailableWriters();
}
