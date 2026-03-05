package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.repository.api.IImageRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Implementation of the {@link IImageService} interface for managing images.
 * <p>
 * This service handles the loading, saving, and management of images, interacting with an {@link IImageRepository}
 * for persistent storage and retrieval. It also provides methods to check the current image status and retrieve
 * available writers for saving images in different formats.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class ImageService implements IImageService {

    /**
     * The repository used for image storage and retrieval.
     */
    private final IImageRepository imageRepository;

    /**
     * The currently loaded image.
     */
    private Image currentImage;

    /**
     * Constructs an {@link ImageService} with the specified image repository.
     *
     * @param imageRepository the repository for image storage and retrieval
     */
    @Inject
    public ImageService(IImageRepository imageRepository) {
        this.imageRepository = imageRepository;
    }

    /**
     * Loads an image from the specified path.
     *
     * @param path the path of the image to load
     * @throws ServiceException if an error occurs while loading the image
     */
    @Override
    public void load(String path) throws ServiceException {
        try {
            currentImage = imageRepository.load(path);
        } catch (RepositoryException e) {
            throw new ServiceException("Error loading image from path: " + path, e);
        }
    }

    /**
     * Saves the current image to the specified path in the given format.
     *
     * @param format the format in which to save the image
     * @param path   the path where the image will be saved
     * @throws ServiceException if an error occurs while saving the image
     */
    @Override
    public void save(String format, String path) throws ServiceException {
        try {
            imageRepository.save(currentImage, format, path);
        } catch (RepositoryException e) {
            throw new ServiceException("Error saving image to path: " + path, e);
        }
    }

    /**
     * Saves the current image to its default path and format.
     *
     * @return the default path where the image was saved
     * @throws ServiceException if an error occurs while saving the image
     */
    @Override
    public String save() throws ServiceException {
        save(currentImage.getDefaultExtension(), currentImage.getDefaultPath());
        return currentImage.getDefaultPath();
    }

    /**
     * Retrieves the currently loaded image.
     *
     * @return the current {@link Image}, or {@code null} if no image is loaded
     */
    @Override
    public Image get() {
        return currentImage;
    }

    /**
     * Sets the current image to the specified {@link Image}.
     *
     * @param image the new current image
     */
    @Override
    public void set(Image image) {
        this.currentImage = image;
    }

    /**
     * Checks if an image is currently loaded.
     *
     * @return {@code true} if an image is loaded, {@code false} otherwise
     */
    @Override
    public boolean imageExists() {
        return currentImage != null;
    }

    /**
     * Retrieves a list of available writers for saving images in different formats.
     *
     * @return a list of {@link Writer} objects representing the available writers
     */
    @Override
    public List<Writer> getAvailableWriters() {
        return imageRepository.getAvailableWriters();
    }
}
