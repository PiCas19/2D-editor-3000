package ch.supsi.os.frontend.model.api;

/**
 * Interface for handling translations in the application.
 *
 * <p>This interface provides methods to retrieve translations for specific keys
 * and access the current translations map.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface ITranslationModel {

    /**
     * Translates a given key into the corresponding text in the current language.
     *
     * @param key the key to translate.
     * @return the translated text, or the key itself if no translation is found.
     */
    String translate(String key);

    /**
     * Retrieves the current translations map as a string representation.
     *
     * <p>This method is typically used for debugging or exporting purposes to
     * examine the available translations.</p>
     *
     * @return a string representation of the current translations map.
     */
    String getCurrentTranslationsMap();
}
