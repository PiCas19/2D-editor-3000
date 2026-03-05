package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.IPreferenceRepository;
import com.google.inject.Singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Implementation of the {@link IPreferenceRepository} interface for managing user preferences in the file system.
 * <p>
 * This class handles loading, saving, and updating preferences using a dedicated properties file located in
 * the user's home directory. If the preferences file or directory does not exist, it creates them with default values.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class FileSystemPreferenceRepository implements IPreferenceRepository {

    private static final String DEFAULT_PREFERENCES_PATH = "/default-user-preferences.properties";
    private static final String userHomeDirectory = System.getProperty("user.home");
    private static final String preferencesDirectory = ".editor2D";
    private static final String preferencesFile = "preferences.properties";
    private static Properties properties;

    /**
     * Constructs a {@link FileSystemPreferenceRepository} and initializes the properties object.
     */
    public FileSystemPreferenceRepository() {
        properties = getPreferences();
    }

    /**
     * Retrieves the path to the preferences directory.
     *
     * @return the {@link Path} of the preferences directory
     */
    private Path getPreferencesDirectoryPath() {
        return Path.of(userHomeDirectory, preferencesDirectory);
    }

    /**
     * Checks if the preferences directory exists.
     *
     * @return {@code true} if the directory exists, {@code false} otherwise
     */
    private boolean preferencesDirectoryExists() {
        return Files.exists(this.getPreferencesDirectoryPath());
    }

    /**
     * Retrieves the path to the preferences file.
     *
     * @return the {@link Path} of the preferences file
     */
    private Path getPreferencesFilePath() {
        return Path.of(userHomeDirectory, preferencesDirectory, preferencesFile);
    }

    /**
     * Checks if the preferences file exists.
     *
     * @return {@code true} if the file exists, {@code false} otherwise
     */
    private boolean preferencesFileExists() {
        return Files.exists(this.getPreferencesFilePath());
    }

    /**
     * Creates the preferences directory if it does not already exist.
     */
    private void createPreferencesDirectory() {
        try {
            Files.createDirectories(this.getPreferencesDirectoryPath());
        } catch (IOException e) {
            System.err.println("Error creating preferences directory: " + e.getMessage());
        }
    }

    /**
     * Creates the preferences file with default values if it does not already exist.
     *
     * @param defaultPreferences the default {@link Properties} to save in the preferences file
     * @return {@code true} if the file was successfully created, {@code false} otherwise
     */
    private boolean createPreferencesFile(Properties defaultPreferences) {
        if (defaultPreferences == null) {
            return false;
        }

        if (!preferencesDirectoryExists()) {
            this.createPreferencesDirectory();
        }

        if (!preferencesFileExists()) {
            try (FileOutputStream outputStream = new FileOutputStream(this.getPreferencesFilePath().toFile())) {
                defaultPreferences.store(outputStream, null);
                return true;
            } catch (IOException e) {
                System.err.println("Error creating preferences file: " + e.getMessage());
                return false;
            }
        }
        return true;
    }

    /**
     * Loads the default preferences from the {@code default-user-preferences.properties} file.
     *
     * @return a {@link Properties} object containing the default preferences
     */
    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        try (InputStream defaultPreferencesStream = this.getClass().getResourceAsStream(DEFAULT_PREFERENCES_PATH)) {
            if (defaultPreferencesStream != null) {
                defaultPreferences.load(defaultPreferencesStream);
            } else {
                System.err.println("Default preferences file not found.");
            }
        } catch (IOException e) {
            System.err.println("Error loading default preferences: " + e.getMessage());
        }
        return defaultPreferences;
    }

    /**
     * Loads preferences from the specified file path.
     *
     * @param path the path to the preferences file
     * @return a {@link Properties} object containing the loaded preferences
     */
    private Properties loadPreferences(Path path) {
        Properties preferences = new Properties();
        try (FileInputStream inputStream = new FileInputStream(path.toFile())) {
            preferences.load(inputStream);
        } catch (IOException e) {
            System.err.println("Error loading preferences: " + e.getMessage());
            return null;
        }
        return preferences;
    }

    /**
     * Saves the current preferences to the preferences file.
     */
    private void savePreferences() {
        try (FileOutputStream outputStream = new FileOutputStream(this.getPreferencesFilePath().toFile())) {
            properties.store(outputStream, null);
        } catch (IOException e) {
            System.err.println("Error saving preferences: " + e.getMessage());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Properties getPreferences() {
        if (properties != null) {
            return properties;
        }

        if (preferencesFileExists()) {
            properties = loadPreferences(this.getPreferencesFilePath());
            return properties;
        }

        properties = this.loadDefaultPreferences();

        if (this.createPreferencesFile(properties)) {
            return properties;
        }
        return new Properties();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void changeSetting(String key, String value) {
        if (key == null || key.isEmpty() || value == null || value.isEmpty()) {
            return;
        }

        if (properties == null) {
            properties = getPreferences();
        }
        properties.setProperty(key, value);
        savePreferences();
    }
}
