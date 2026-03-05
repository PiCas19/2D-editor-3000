package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.ITranslationRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import com.google.inject.Singleton;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

/**
 * Implementation of the {@link ITranslationRepository} interface for managing translations
 * and localization using properties files.
 * <p>
 * This class loads translations from properties files located in the {@code src/main/resources/i18n}
 * directory and supports operations such as retrieving available languages, loading translations by
 * language tag, and retrieving translation keys.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TranslationPropertiesRepository implements ITranslationRepository {
    /**
     * The current {@link ResourceBundle} representing the active translations.
     */
    private ResourceBundle currentResourceBundle;

    /**
     * Default constructor.
     */
    public TranslationPropertiesRepository() {}

    /**
     * {@inheritDoc}
     */
    @Override
    public Properties loadLanguageByLanguageTag(String languageTag) {
        currentResourceBundle = getResourceBundleByLanguageTag(languageTag);
        Properties properties = new Properties();
        Enumeration<String> keys = currentResourceBundle.getKeys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            properties.put(key, currentResourceBundle.getString(key));
        }
        return properties;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getKey(String value, String languageTag) {
        ResourceBundle translationBundle = getResourceBundleByLanguageTag(languageTag);
        for (String key : translationBundle.keySet()) {
            if (translationBundle.getString(key).equals(value)) {
                return key;
            }
        }
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ResourceBundle getCurrentResourceBundle() {
        return currentResourceBundle;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<String> getAvailableLanguages() throws RepositoryException {
        Set<String> availableLanguages = new HashSet<>();
        try {
            Path i18nPath = Paths.get("src/main/resources/i18n");

            try (Stream<Path> files = Files.list(i18nPath)) {
                files.filter(file -> {
                            String fileName = file.getFileName().toString();
                            return fileName.startsWith("labels_") && fileName.endsWith(".properties");
                        })
                        .forEach(file -> {
                            String fileName = file.getFileName().toString();
                            String langTag = fileName
                                    .replace("labels_", "")
                                    .replace(".properties", "");
                            availableLanguages.add(langTag);
                        });
            }
        } catch (Exception e) {
            throw new RepositoryException("Error loading available languages", e);
        }

        return availableLanguages;
    }

    /**
     * Retrieves a {@link ResourceBundle} for the specified language tag.
     *
     * @param languageTag the language tag (e.g., "en", "it") to load the bundle for
     * @return the {@link ResourceBundle} for the specified language tag, or {@code null} if not found
     */
    private ResourceBundle getResourceBundleByLanguageTag(String languageTag) {
        try {
            return ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));
        } catch (MissingResourceException e) {
            System.err.println("Resource bundle not found for language tag: " + languageTag);
            return null;
        }
    }
}
