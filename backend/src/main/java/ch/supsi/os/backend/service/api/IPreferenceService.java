package ch.supsi.os.backend.service.api;

/**
 * Service interface for managing user preferences.
 * <p>
 * This interface defines methods to save and retrieve application preferences
 * by their keys.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IPreferenceService {

    /**
     * Saves a preference with the specified key and value.
     *
     * @param key   the key of the preference to save
     * @param value the value to associate with the key
     */
    void savePreference(String key, String value);

    /**
     * Retrieves the value of a preference by its key.
     *
     * @param key the key of the preference to retrieve
     * @return the value associated with the specified key, or {@code null} if the key does not exist
     */
    String getPreference(String key);
}
