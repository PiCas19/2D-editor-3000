package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.repository.api.ITranslationRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IPreferenceService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

/**
 * Implementation of the {@link ITranslationService} interface using {@link ResourceBundle}.
 * <p>
 * This service provides translation functionalities, allowing translation keys to be resolved
 * to localized strings based on the current language. The translations are loaded from a
 * {@link ITranslationRepository}.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TranslationServiceResourceBundle implements ITranslationService {

    /**
     * The repository for retrieving translation data.
     */
    private final ITranslationRepository repository;

    /**
     * The current language tag (e.g., "en-US").
     */
    private String currentLanguage;

    /**
     * The currently loaded translations as a {@link Properties} object.
     */
    private Properties currentTranslations;

    /**
     * Constructs a {@link TranslationServiceResourceBundle} with the specified repository and preference service.
     *
     * @param repository        the repository for translation data
     * @param preferenceService the preference service for retrieving user settings
     */
    @Inject
    public TranslationServiceResourceBundle(ITranslationRepository repository, IPreferenceService preferenceService) {
        this.repository = repository;
        this.currentLanguage = preferenceService.getPreference("language-tag");
        if (this.currentLanguage == null || this.currentLanguage.isEmpty()) {
            this.currentLanguage = "en-US";
        }
        this.currentTranslations = repository.loadLanguageByLanguageTag(currentLanguage);
    }

    /**
     * Translates the given key to the corresponding localized string.
     *
     * @param key the translation key
     * @return the localized string, or the key itself if no translation is found
     */
    @Override
    public String translate(String key) {
        if (currentTranslations == null) {
            currentTranslations = repository.loadLanguageByLanguageTag(currentLanguage);
        }
        return currentTranslations != null ? currentTranslations.getProperty(key, key) : key;
    }

    /**
     * Sets the current language and reloads translations.
     *
     * @param language the new language tag (e.g., "en-US")
     */
    @Override
    public void setLanguage(String language) {
        if (language != null && !language.isEmpty()) {
            currentLanguage = language;
            currentTranslations = repository.loadLanguageByLanguageTag(language);
        }
    }

    /**
     * Retrieves the translation key corresponding to the given value in the current language.
     *
     * @param value the localized value
     * @return the corresponding translation key, or {@code null} if not found
     */
    @Override
    public String getTranslationKey(String value) {
        return repository.getKey(value, currentLanguage);
    }

    /**
     * Retrieves the set of available languages.
     *
     * @return a {@link Set} of available language tags
     * @throws ServiceException if an error occurs while retrieving the languages
     */
    @Override
    public Set<String> getAvailableLanguages() throws ServiceException {
        try {
            return repository.getAvailableLanguages();
        } catch (RepositoryException e) {
            throw new ServiceException("Couldn't load available languages from repository", e);
        }
    }

    /**
     * Retrieves the current {@link ResourceBundle} for translations.
     *
     * @return the current resource bundle
     */
    @Override
    public ResourceBundle getCurrentResourceBundle() {
        return repository.getCurrentResourceBundle();
    }
}
