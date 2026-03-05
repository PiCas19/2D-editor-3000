package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.repository.api.ITranslationRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IPreferenceService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.impl.TranslationServiceResourceBundle;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.mockito.Mockito;

import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

import static org.mockito.Mockito.when;

public class TranslationServiceTestModule extends AbstractModule {
    @Override
    protected void configure() {
        ITranslationRepository repositoryMock = Mockito.mock(ITranslationRepository.class);
        IPreferenceService preferenceServiceMock = Mockito.mock(IPreferenceService.class);

        when(preferenceServiceMock.getPreference("language-tag")).thenReturn("it-IT");

        Properties itProps = new Properties();
        itProps.setProperty("hello", "Ciao");

        Properties enProps = new Properties();
        enProps.setProperty("hello", "Hello");

        when(repositoryMock.loadLanguageByLanguageTag("it-IT")).thenReturn(itProps);
        when(repositoryMock.loadLanguageByLanguageTag("en-US")).thenReturn(enProps);
        when(repositoryMock.getKey("Ciao", "it-IT")).thenReturn("hello");

        try {
            when(repositoryMock.getAvailableLanguages()).thenReturn(Set.of("en-US", "it-IT"));
        } catch (RepositoryException e) {
            throw new RuntimeException(e);
        }

        ResourceBundle rbMock = Mockito.mock(ResourceBundle.class);
        when(rbMock.getLocale()).thenReturn(java.util.Locale.ROOT);
        when(repositoryMock.getCurrentResourceBundle()).thenReturn(rbMock);

        bind(ITranslationRepository.class).toInstance(repositoryMock);
        bind(IPreferenceService.class).toInstance(preferenceServiceMock);
        bind(ITranslationService.class).to(TranslationServiceResourceBundle.class).in(Scopes.SINGLETON);
    }
}
