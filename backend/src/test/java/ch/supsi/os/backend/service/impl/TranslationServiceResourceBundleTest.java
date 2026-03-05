package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.config.service.TranslationServiceTestModule;
import ch.supsi.os.backend.repository.api.ITranslationRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IPreferenceService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

class TranslationServiceResourceBundleTest {

    @Inject
    private ITranslationService translationService;

    @Inject
    private IPreferenceService preferenceServiceMock;

    @Inject
    private ITranslationRepository repositoryMock;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new TranslationServiceTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testTranslateKeyExists() {
        assertEquals("Ciao", translationService.translate("hello"));
    }

    @Test
    void testTranslateKeyNotFound() {
        assertEquals("unknownKey", translationService.translate("unknownKey"));
    }

    @Test
    void testTranslateWithNullTranslations() {
        when(repositoryMock.loadLanguageByLanguageTag("it-IT")).thenReturn(null);
        assertEquals("unknownKey", translationService.translate("unknownKey"));
    }

    @Test
    void testTranslateWithNullTranslationsStillNullAfterReload() {
        when(repositoryMock.loadLanguageByLanguageTag("fr-FR")).thenReturn(null);
        translationService.setLanguage("fr-FR");
        assertEquals("hello", translationService.translate("hello"));
    }

    @Test
    void testSetLanguageValid() {
        when(repositoryMock.loadLanguageByLanguageTag("en-US")).thenReturn(new Properties());
        translationService.setLanguage("en-US");
        assertEquals("hello", translationService.translate("hello"));
    }

    @Test
    void testSetLanguageEmpty() {
        translationService.setLanguage("");
        assertEquals("Ciao", translationService.translate("hello"));
    }

    @Test
    void testSetLanguageNull() {
        translationService.setLanguage(null);
        assertEquals("Ciao", translationService.translate("hello"));
    }

    @Test
    void testGetTranslationKey() {
        assertEquals("hello", translationService.getTranslationKey("Ciao"));
    }

    @Test
    void testGetAvailableLanguages() throws Exception {
        Set<String> langs = translationService.getAvailableLanguages();
        assertTrue(langs.contains("en-US"));
        assertTrue(langs.contains("it-IT"));
    }

    @Test
    void testGetAvailableLanguagesRepositoryException() throws Exception {
        doThrow(new RepositoryException("Error")).when(repositoryMock).getAvailableLanguages();
        assertThrows(ServiceException.class, () -> translationService.getAvailableLanguages());
    }

    @Test
    void testGetCurrentResourceBundle() {
        ResourceBundle rb = translationService.getCurrentResourceBundle();
        assertNotNull(rb);
    }

    @Test
    void testDefaultLanguageIfNullPreference() {
        when(preferenceServiceMock.getPreference("language-tag")).thenReturn(null);
        when(repositoryMock.loadLanguageByLanguageTag("en-US")).thenReturn(new Properties());
        TranslationServiceResourceBundle svc = new TranslationServiceResourceBundle(repositoryMock, preferenceServiceMock);
        assertEquals("hello", svc.translate("hello"));
    }

    @Test
    void testDefaultLanguageIfEmptyPreference() {
        when(preferenceServiceMock.getPreference("language-tag")).thenReturn("");
        when(repositoryMock.loadLanguageByLanguageTag("en-US")).thenReturn(new Properties());
        TranslationServiceResourceBundle svc = new TranslationServiceResourceBundle(repositoryMock, preferenceServiceMock);
        assertEquals("hello", svc.translate("hello"));
    }
}
