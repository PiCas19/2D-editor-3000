package ch.supsi.os.backend.repository.api;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Writer;

import java.util.List;

/**
 * Repository interface for managing image operations.
 * <p>
 * This interface defines methods for loading, saving, and retrieving metadata about available writers
 * for image files.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IImageRepository {

    /**
     * Loads an image from the specified file path.
     *
     * @param path the path of the image file to load
     * @return an {@link Image} object representing the loaded image
     * @throws RepositoryException if an error occurs while loading the image
     */
    Image load(String path) throws RepositoryException;

    /**
     * Saves the given image to the specified file path in the specified format.
     *
     * @param image  the {@link Image} object to save
     * @param format the format in which to save the image (e.g., "png", "jpg")
     * @param path   the path where the image should be saved
     * @throws RepositoryException if an error occurs while saving the image
     */
    void save(Image image, String format, String path) throws RepositoryException;

    /**
     * Retrieves a list of available writers for saving images.
     *
     * @return a {@link List} of {@link Writer} objects representing the available writers
     */
    List<Writer> getAvailableWriters();
}
