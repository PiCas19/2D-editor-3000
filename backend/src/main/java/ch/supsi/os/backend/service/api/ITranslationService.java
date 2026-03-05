package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.service.exception.ServiceException;

import java.util.ResourceBundle;
import java.util.Set;

/**
 * Service interface for managing translations and localization.
 * <p>
 * This interface defines methods for translating keys, managing the active language,
 * retrieving translation keys by values, and providing available languages and the current resource bundle.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ITranslationService {

    /**
     * Translates the specified key into the currently active language.
     *
     * @param key the key to translate
     * @return the translation associated with the specified key
     */
    String translate(String key);

    /**
     * Sets the active language for translations.
     *
     * @param language the language tag (e.g., "en", "it") to set as active
     */
    void setLanguage(String language);

    /**
     * Retrieves the translation key corresponding to the specified value in the active language.
     *
     * @param value the translated value
     * @return the key associated with the specified value, or {@code null} if not found
     */
    String getTranslationKey(String value);

    /**
     * Retrieves the set of available languages supported by the application.
     *
     * @return a {@link Set} of language tags representing available languages
     * @throws ServiceException if an error occurs while retrieving the available languages
     */
    Set<String> getAvailableLanguages() throws ServiceException;

    /**
     * Retrieves the current {@link ResourceBundle} used for translations.
     *
     * @return the {@link ResourceBundle} object representing the current translations
     */
    ResourceBundle getCurrentResourceBundle();
}
