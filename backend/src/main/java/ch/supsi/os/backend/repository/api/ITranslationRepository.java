package ch.supsi.os.backend.repository.api;

import ch.supsi.os.backend.repository.exception.RepositoryException;

import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

/**
 * Repository interface for managing translations and localization resources.
 * <p>
 * This interface defines methods to load translations, retrieve keys or values for specific translations,
 * and manage available languages for localization.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ITranslationRepository {

    /**
     * Loads translation properties for a specific language identified by its language tag.
     *
     * @param languageTag the language tag (e.g., "en", "it") for the desired translations
     * @return a {@link Properties} object containing the translations for the specified language
     */
    Properties loadLanguageByLanguageTag(String languageTag);

    /**
     * Retrieves the key corresponding to a specific translation value in a given language.
     *
     * @param value       the translation value
     * @param languageTag the language tag (e.g., "en", "it") for the desired language
     * @return the key corresponding to the specified translation value
     */
    String getKey(String value, String languageTag);

    /**
     * Retrieves the set of all available languages supported by the application.
     *
     * @return a {@link Set} of language tags representing available languages
     * @throws RepositoryException if an error occurs while retrieving the available languages
     */
    Set<String> getAvailableLanguages() throws RepositoryException;

    /**
     * Retrieves the current {@link ResourceBundle} used for translations.
     *
     * @return the {@link ResourceBundle} object representing the current translations
     */
    ResourceBundle getCurrentResourceBundle();
}
