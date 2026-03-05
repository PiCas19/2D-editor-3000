package ch.supsi.os.backend.application;

import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Controller for managing image operations.
 * <p>
 * This class uses {@link IImageService} to handle image-related functionality,
 * {@link ISerializerService} to serialize responses, and {@link TranslationController}
 * to provide localized messages.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class ImageController {

    /**
     * Service used to manage image operations.
     */
    private final IImageService imageService;

    /**
     * Service used to serialize responses.
     */
    private final ISerializerService serializerService;

    /**
     * Service used for translating messages.
     */
    private final ITranslationService translationService;

    /**
     * Constructor for dependency injection.
     *
     * @param imageService         the service for handling image operations
     * @param serializerService    the service for serializing responses
     * @param translationService the service for message translations
     */
    @Inject
    public ImageController(IImageService imageService, ISerializerService serializerService, ITranslationService translationService) {
        this.imageService = imageService;
        this.serializerService = serializerService;
        this.translationService = translationService;
    }
    /**
     * Loads an image from the given path.
     *
     * @param path the path to the image to be loaded
     * @return a serialized {@link RequestResponse} indicating success or failure
     */
    public String loadImage(String path) {
        try {
            imageService.load(path);
            return serializerService.serialize(RequestResponse.success(translationService.translate("ImageLoaded"), path));
        } catch (ServiceException e) {
            return serializerService.serialize(RequestResponse.error(e.getMessage()));
        }
    }

    /**
     * Retrieves the data of the currently loaded image in serialized format.
     *
     * @return a serialized representation of the current image data
     */
    public String getCurrentImageData() {
        return serializerService.serialize(imageService.get());
    }
    /**
     * Checks if an image is currently loaded.
     *
     * @return a string representation of whether an image exists (true/false)
     */
    public String imageExists() {
        return String.valueOf(imageService.imageExists());
    }
}
