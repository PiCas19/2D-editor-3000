package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.TranslationController;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Implementation of the {@link ITranslationModel} interface, managing translation operations.
 *
 * <p>This class interacts with the backend {@link TranslationController} to provide translations
 * for given keys and fetch the current map of translations for the active language.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TranslationModel implements ITranslationModel {

    private final TranslationController backendController;

    /**
     * Constructs a {@code TranslationModel} with the specified backend controller.
     *
     * @param backendController the controller responsible for handling translation operations in the backend.
     */
    @Inject
    public TranslationModel(TranslationController backendController) {
        this.backendController = backendController;
    }

    /**
     * Translates a given key into the corresponding string in the active language.
     *
     * @param key the translation key to be translated.
     * @return the translated string associated with the given key.
     */
    @Override
    public String translate(String key) {
        return backendController.translate(key);
    }

    /**
     * Retrieves the current map of translations for the active language.
     *
     * <p>The map is represented as a JSON string containing key-value pairs for the translations.</p>
     *
     * @return a JSON string representing the current translations map.
     */
    @Override
    public String getCurrentTranslationsMap() {
        return backendController.getCurrentTranslationsMap();
    }
}
