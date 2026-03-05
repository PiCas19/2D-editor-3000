package ch.supsi.os.backend.application;

import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.domain.wrapper.WriterList;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Controller for managing persistence operations related to images.
 * <p>
 * This class interacts with {@link IImageService} to handle image saving operations,
 * {@link ISerializerService} to serialize responses, and {@link TranslationController}
 * to provide localized feedback.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PersistenceController {

    /**
     * Service used to manage image-related operations.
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
    public PersistenceController(IImageService imageService, ISerializerService serializerService, ITranslationService translationService) {
        this.imageService = imageService;
        this.serializerService = serializerService;
        this.translationService = translationService;
    }

    /**
     * Retrieves the list of available image writers.
     *
     * @return a serialized {@link WriterList} containing all available writers
     */
    public String getAvailableWriters() {
        List<Writer> writerList = imageService.getAvailableWriters();
        WriterList wrappedWriters = new WriterList(writerList);
        return serializerService.serialize(wrappedWriters);
    }

    /**
     * Saves the currently loaded image to the specified path using the given format.
     *
     * @param format the format in which to save the image
     * @param path   the path where the image should be saved
     * @return a serialized {@link RequestResponse} indicating success or failure
     */
    public String save(String format, String path) {
        RequestResponse requestResponse;
        if (!imageExists()) {
            requestResponse = RequestResponse.error(translationService.translate("SaveFailNoImageLoaded"));
            return serializerService.serialize(requestResponse);
        }
        try {
            imageService.save(format, path);
            requestResponse = RequestResponse.success(translationService.translate("ImageSaved"), path);
        } catch (ServiceException ex) {
            ex.printStackTrace();
            requestResponse = RequestResponse.error(ex.getMessage());
        }
        return serializerService.serialize(requestResponse);
    }

    /**
     * Saves the currently loaded image using a default path and format.
     *
     * @return a serialized {@link RequestResponse} indicating success or failure
     */
    public String save() {
        RequestResponse requestResponse;
        if (!imageExists()) {
            requestResponse = RequestResponse.error(translationService.translate("SaveFailNoImageLoaded"));
            return serializerService.serialize(requestResponse);
        }
        try {
            String path = imageService.save();
            requestResponse = RequestResponse.success(translationService.translate("ImageSaved"),path);
        } catch (ServiceException ex) {
            ex.printStackTrace();
            requestResponse = RequestResponse.error(translationService.translate("ImageSaved"));
        }
        return serializerService.serialize(requestResponse);
    }

    /**
     * Checks whether an image is currently loaded.
     *
     * @return {@code true} if an image is loaded, {@code false} otherwise
     */
    public boolean imageExists() {
        return imageService.imageExists();
    }

}
