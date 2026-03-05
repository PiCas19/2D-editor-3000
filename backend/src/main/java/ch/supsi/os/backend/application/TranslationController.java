package ch.supsi.os.backend.application;

import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.wrapper.ResourceBundleAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ResourceBundle;

/**
 * Controller for managing translations and language settings.
 * <p>
 * This class interacts with {@link ITranslationService} to handle translation-related functionality
 * and uses {@link ISerializerService} to serialize translation data.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TranslationController {

    /**
     * Service for managing translations and language settings.
     */
    private final ITranslationService translationService;

    /**
     * Service for serializing responses.
     */
    private final ISerializerService serializerService;

    /**
     * Constructor for dependency injection.
     *
     * @param translationService the service for managing translations
     * @param serializerService  the service for serializing responses
     */
    @Inject
    public TranslationController(ITranslationService translationService, ISerializerService serializerService) {
        this.translationService = translationService;
        this.serializerService = serializerService;
    }

    /**
     * Sets the application's current language.
     *
     * @param language the language code to set (e.g., "en", "it")
     */
    public void setLanguage(String language) {
        translationService.setLanguage(language);
    }

    /**
     * Translates a given key into the current language.
     *
     * @param key the key to translate
     * @return the translated string
     */
    public String translate(String key) {
        return translationService.translate(key);
    }

    /**
     * Retrieves the current translations as a serialized map.
     *
     * @return a serialized {@link ResourceBundleAdapter} representing the current translations
     */
    public String getCurrentTranslationsMap() {
        ResourceBundle resourceBundle = translationService.getCurrentResourceBundle();
        return serializerService.serialize(new ResourceBundleAdapter(resourceBundle));
    }
}
