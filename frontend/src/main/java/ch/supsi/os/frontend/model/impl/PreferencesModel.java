package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.PreferencesController;
import ch.supsi.os.frontend.model.api.IPreferencesModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Implementation of the {@link IPreferencesModel} interface, managing application preferences.
 *
 * <p>This class interacts with the backend {@link PreferencesController} to load and save user preferences,
 * such as the current language. It ensures that preferences are properly fetched and updated.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PreferencesModel implements IPreferencesModel {

    private final PreferencesController preferences;
    private String currentLanguage;

    /**
     * Constructs a {@code PreferencesModel} with the specified {@link PreferencesController}.
     *
     * @param preferences the controller responsible for managing preferences in the backend.
     */
    @Inject
    public PreferencesModel(PreferencesController preferences) {
        this.preferences = preferences;
    }

    /**
     * Loads the user's preferences from the backend.
     *
     * <p>Specifically, it fetches the preferred language tag and sets it as the current language.
     * If the fetched language is null or empty, the default language "en-US" is used.
     * Any errors during the loading process are logged to {@code System.err}.</p>
     */
    @Override
    public void loadPreferences() {
        try {
            String fetchedLanguage = preferences.getPreference("language-tag");
            currentLanguage = (fetchedLanguage != null && !fetchedLanguage.isEmpty()) ? fetchedLanguage : "en-US";
        } catch (Exception e) {
            System.err.println("Failed to load preferences: " + e.getMessage());
        }
    }

    /**
     * Retrieves the currently set language.
     *
     * @return the current language tag.
     */
    @Override
    public String getCurrentLanguage() {
        return currentLanguage;
    }

    /**
     * Changes the application's language and saves the new preference to the backend.
     *
     * <p>The new language tag is saved, and the internal {@code currentLanguage} field is updated.
     * Any errors during the saving process are logged to {@code System.err}.</p>
     *
     * @param language the new language tag to be set and saved.
     */
    @Override
    public void changeLanguage(String language) {
        try {
            preferences.savePreference("language-tag", language);
            currentLanguage = language;
        } catch (Exception e) {
            System.err.println("Failed to update language: " + e.getMessage());
        }
    }
}
