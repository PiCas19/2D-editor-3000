package ch.supsi.os.backend.repository.api;

import java.util.Properties;

/**
 * Repository interface for managing application preferences.
 * <p>
 * This interface defines methods to retrieve and update application settings.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IPreferenceRepository {

    /**
     * Retrieves all application preferences as a {@link Properties} object.
     *
     * @return a {@link Properties} object containing all preferences
     */
    Properties getPreferences();

    /**
     * Updates or changes a specific application setting.
     *
     * @param key   the key of the setting to update
     * @param value the new value to assign to the setting
     */
    void changeSetting(String key, String value);
}
