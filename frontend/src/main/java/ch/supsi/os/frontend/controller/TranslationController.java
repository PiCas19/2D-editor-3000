package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ResourceBundle;

/**
 * The TranslationController is responsible for handling translation-related operations.
 * It interacts with the translation model and the deserializer to manage and fetch translations.
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring a single instance is created and used.</p>
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Provide translations for a given key.</li>
 *   <li>Fetch the current translations as a {@link ResourceBundle}.</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class TranslationController {
    private final ITranslationModel model;
    private final IDeserializer deserializer;

    /**
     * Constructs a {@code TranslationController} with the specified model and deserializer.
     *
     * @param model       the translation model that provides translation data
     * @param deserializer the deserializer used to convert data into a {@link ResourceBundle}
     */
    @Inject
    public TranslationController(ITranslationModel model, IDeserializer deserializer) {
        this.model = model;
        this.deserializer = deserializer;
    }

    /**
     * Translates a given key to its corresponding localized string.
     *
     * @param key the key to translate
     * @return the translated string
     */
    public String translate(String key) {
        return model.translate(key);
    }

    /**
     * Retrieves the current translations as a {@link ResourceBundle}.
     *
     * @return a {@link ResourceBundle} containing the current translations
     * @throws JsonProcessingException if an error occurs while processing the JSON translations
     */
    public ResourceBundle getCurrentResourceBundle() throws JsonProcessingException {
        String translationsMap = model.getCurrentTranslationsMap();
        return deserializer.toResourceBundle(translationsMap);
    }
}
