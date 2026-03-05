package ch.supsi.os.backend.application;

import ch.supsi.os.backend.service.api.IPreferenceService;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Controller for managing application preferences.
 * <p>
 * This class interacts with {@link IPreferenceService} to retrieve and store user preferences.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PreferencesController {

    /**
     * Service for managing preferences.
     */
    private final IPreferenceService preferencesManager;

    /**
     * Constructor for dependency injection.
     *
     * @param preferencesManager the service for handling preference operations
     */
    @Inject
    public PreferencesController(IPreferenceService preferencesManager) {
        this.preferencesManager = preferencesManager;
    }

    /**
     * Retrieves the value of a preference by its key.
     *
     * @param key the key of the preference to retrieve
     * @return the value of the preference, or {@code null} if the key does not exist
     */
    public String getPreference(String key) {
        return preferencesManager.getPreference(key);
    }

    /**
     * Saves or updates a preference with the given key and value.
     *
     * @param key   the key of the preference to save or update
     * @param value the value to associate with the key
     */
    public void savePreference(String key, String value) {
        preferencesManager.savePreference(key, value);
    }
}
