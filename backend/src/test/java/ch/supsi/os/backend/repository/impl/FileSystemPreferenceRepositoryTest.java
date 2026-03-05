package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.config.repository.FileSystemPreferenceRepositoryTestModule;
import ch.supsi.os.backend.repository.api.IPreferenceRepository;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class FileSystemPreferenceRepositoryTest {

    @Inject
    private IPreferenceRepository preferenceRepository;

    private Path preferencesFilePath;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new FileSystemPreferenceRepositoryTestModule());
        injector.injectMembers(this);

        preferencesFilePath = Path.of(System.getProperty("user.home"), ".editor2D", "preferences.properties");

        if (Files.exists(preferencesFilePath)) {
            try {
                Files.delete(preferencesFilePath);
            } catch (Exception e) {
                fail("Failed to clean up preferences file before tests.");
            }
        }
    }


    @Test
    void testChangeSettingUpdatesPreferences() {
        preferenceRepository.changeSetting("testKey", "testValue");

        Properties preferences = preferenceRepository.getPreferences();
        assertEquals("testValue", preferences.getProperty("testKey"), "Preference 'testKey' should be updated to 'testValue'.");

        assertTrue(Files.exists(preferencesFilePath), "Preferences file should exist after updating settings.");
    }

    @Test
    void testChangeSettingPersistsToFile() {
        preferenceRepository.changeSetting("persistentKey", "persistentValue");

        Properties reloadedPreferences = new Properties();
        try (var inputStream = Files.newInputStream(preferencesFilePath)) {
            reloadedPreferences.load(inputStream);
        } catch (Exception e) {
            fail("Failed to read preferences file.");
        }

        assertEquals("persistentValue", reloadedPreferences.getProperty("persistentKey"), "Preferences file should persist the updated key.");
    }

    @Test
    void testLoadPreferencesFileNotFound() {
        if (Files.exists(preferencesFilePath)) {
            try {
                Files.delete(preferencesFilePath);
            } catch (Exception e) {
                fail("Failed to clean up preferences file before test.");
            }
        }

        Properties preferences = preferenceRepository.getPreferences();

        assertNotNull(preferences, "Preferences should not be null even if file is missing.");
    }
}
