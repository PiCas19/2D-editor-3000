package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.repository.api.IPreferenceRepository;
import ch.supsi.os.backend.service.api.IPreferenceService;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Properties;

/**
 * Implementation of the {@link IPreferenceService} interface for managing user preferences.
 * <p>
 * This service provides methods to save and retrieve user preferences, delegating the storage
 * and retrieval logic to an {@link IPreferenceRepository}.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PreferenceService implements IPreferenceService {

    /**
     * The repository used for storing and retrieving preferences.
     */
    private final IPreferenceRepository repository;

    /**
     * Constructs a {@link PreferenceService} with the specified preference repository.
     *
     * @param repository the {@link IPreferenceRepository} used for preference management
     */
    @Inject
    private PreferenceService(IPreferenceRepository repository) {
        this.repository = repository;
    }

    /**
     * Saves a user preference.
     * <p>
     * The preference is identified by a key-value pair and stored in the repository.
     * </p>
     *
     * @param key   the preference key
     * @param value the preference value
     */
    @Override
    public void savePreference(String key, String value) {
        repository.changeSetting(key, value);
    }

    /**
     * Retrieves a user preference.
     * <p>
     * The preference is identified by its key and fetched from the repository.
     * </p>
     *
     * @param key the preference key
     * @return the preference value associated with the key, or {@code null} if not found
     */
    @Override
    public String getPreference(String key) {
        Properties properties = repository.getPreferences();
        return properties.getProperty(key);
    }
}
