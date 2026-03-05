package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.config.repository.TranslationPropertiesRepositoryTestModule;
import ch.supsi.os.backend.repository.api.ITranslationRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TranslationPropertiesRepositoryTest {

    private TranslationPropertiesRepository repository;
    private ResourceBundle mockBundle;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new TranslationPropertiesRepositoryTestModule());
        repository = (TranslationPropertiesRepository) injector.getInstance(ITranslationRepository.class);

        mockBundle = mock(ResourceBundle.class);
        when(mockBundle.getKeys()).thenReturn(Collections.enumeration(Arrays.asList("key1", "key2")));
        when(mockBundle.getString("key1")).thenReturn("value1");
        when(mockBundle.getString("key2")).thenReturn("value2");
    }

    @Test
    void testLoadLanguageByLanguageTag() {
        try (MockedStatic<ResourceBundle> mockedStatic = mockStatic(ResourceBundle.class)) {
            mockedStatic.when(() -> ResourceBundle.getBundle(eq("i18n.labels"), any(Locale.class)))
                    .thenReturn(mockBundle);

            Properties props = repository.loadLanguageByLanguageTag("en");

            assertNotNull(props);
            assertEquals("value1", props.get("key1"));
            assertEquals("value2", props.get("key2"));
        }
    }


    @Test
    void testGetKey() {
        try (MockedStatic<ResourceBundle> mockedStatic = mockStatic(ResourceBundle.class)) {
            ResourceBundle mockBundleForGet = mock(ResourceBundle.class);
            when(mockBundleForGet.keySet()).thenReturn(Set.of("test.key"));
            when(mockBundleForGet.getString("test.key")).thenReturn("Test Value");

            mockedStatic.when(() -> ResourceBundle.getBundle(eq("i18n.labels"), any(Locale.class)))
                    .thenReturn(mockBundleForGet);

            String key = repository.getKey("Test Value", "en");
            assertEquals("test.key", key);
        }
    }

    @Test
    void testGetKeyNotFound() {
        try (MockedStatic<ResourceBundle> mockedStatic = mockStatic(ResourceBundle.class)) {
            ResourceBundle mockBundleForGet = mock(ResourceBundle.class);
            when(mockBundleForGet.keySet()).thenReturn(Set.of("test.key"));
            when(mockBundleForGet.getString("test.key")).thenReturn("Different Value");

            mockedStatic.when(() -> ResourceBundle.getBundle(eq("i18n.labels"), any(Locale.class)))
                    .thenReturn(mockBundleForGet);

            String key = repository.getKey("Nonexistent Value", "en");
            assertNull(key);
        }
    }

    @Test
    void testGetCurrentResourceBundle() {
        try (MockedStatic<ResourceBundle> mockedStatic = mockStatic(ResourceBundle.class)) {
            mockedStatic.when(() -> ResourceBundle.getBundle(eq("i18n.labels"), any(Locale.class)))
                    .thenReturn(mockBundle);

            repository.loadLanguageByLanguageTag("en");
            ResourceBundle currentBundle = repository.getCurrentResourceBundle();

            assertNotNull(currentBundle);
            assertEquals(mockBundle, currentBundle);
        }
    }

    @Test
    void testGetAvailableLanguages() throws RepositoryException, IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class);
             MockedStatic<Paths> mockedPaths = mockStatic(Paths.class)) {

            Path mockPath = mock(Path.class);
            Path file1 = mock(Path.class);
            Path file2 = mock(Path.class);

            when(Paths.get("src/main/resources/i18n")).thenReturn(mockPath);
            when(Files.list(mockPath)).thenReturn(Stream.of(file1, file2));

            Path fileName1 = mock(Path.class);
            Path fileName2 = mock(Path.class);
            when(file1.getFileName()).thenReturn(fileName1);
            when(file2.getFileName()).thenReturn(fileName2);
            when(fileName1.toString()).thenReturn("labels_en.properties");
            when(fileName2.toString()).thenReturn("labels_it.properties");

            Set<String> languages = repository.getAvailableLanguages();

            assertNotNull(languages);
            assertTrue(languages.contains("en"));
            assertTrue(languages.contains("it"));
            assertEquals(2, languages.size());
        }
    }

    @Test
    void testGetAvailableLanguagesError() {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            when(Files.list(any(Path.class))).thenThrow(new SecurityException("Test exception"));

            assertThrows(RepositoryException.class, () -> repository.getAvailableLanguages());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}