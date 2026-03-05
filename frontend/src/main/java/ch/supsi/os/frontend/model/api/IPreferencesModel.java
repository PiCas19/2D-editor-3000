package ch.supsi.os.frontend.model.api;

/**
 * Interface for managing application preferences, including language settings.
 *
 * <p>This interface allows for loading and managing user preferences, such as the current language
 * used in the application, and provides methods for updating those preferences.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IPreferencesModel {

    /**
     * Loads user preferences from the storage medium.
     */
    void loadPreferences();

    /**
     * Retrieves the current language setting.
     *
     * @return a {@code String} representing the current language code (e.g., "en", "it").
     */
    String getCurrentLanguage();

    /**
     * Changes the application's language setting.
     *
     * @param language a {@code String} representing the new language code (e.g., "en", "it").
     */
    void changeLanguage(String language);
}
