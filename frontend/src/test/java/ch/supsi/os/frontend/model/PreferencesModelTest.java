package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.PreferencesController;
import ch.supsi.os.frontend.model.impl.PreferencesModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class PreferencesModelTest {

    private PreferencesController mockPreferences;
    private PreferencesModel preferencesModel;

    @BeforeEach
    void setUp() {
        mockPreferences = Mockito.mock(PreferencesController.class);
        preferencesModel = new PreferencesModel(mockPreferences);
    }

    @Test
    void testLoadPreferencesWithValidLanguage() {
        when(mockPreferences.getPreference("language-tag")).thenReturn("it-CH");
        preferencesModel.loadPreferences();
        assertEquals("it-CH", preferencesModel.getCurrentLanguage());
        verify(mockPreferences).getPreference("language-tag");
    }

    @Test
    void testLoadPreferencesWithNullLanguage() {
        when(mockPreferences.getPreference("language-tag")).thenReturn(null);
        preferencesModel.loadPreferences();
        assertEquals("en-US", preferencesModel.getCurrentLanguage());
        verify(mockPreferences).getPreference("language-tag");
    }

    @Test
    void testLoadPreferencesWithEmptyLanguage() {
        when(mockPreferences.getPreference("language-tag")).thenReturn("");
        preferencesModel.loadPreferences();
        assertEquals("en-US", preferencesModel.getCurrentLanguage());
        verify(mockPreferences).getPreference("language-tag");
    }

    @Test
    void testLoadPreferencesThrowsException() {
        doThrow(new RuntimeException("Mock exception")).when(mockPreferences).getPreference("language-tag");
        preferencesModel.loadPreferences();
        assertNull(preferencesModel.getCurrentLanguage());
        verify(mockPreferences).getPreference("language-tag");
    }

    @Test
    void testGetCurrentLanguageInitiallyNull() {
        assertNull(preferencesModel.getCurrentLanguage());
    }

    @Test
    void testChangeLanguageSuccess() {
        preferencesModel.changeLanguage("fr-CH");
        verify(mockPreferences).savePreference("language-tag", "fr-CH");
        assertEquals("fr-CH", preferencesModel.getCurrentLanguage());
    }

    @Test
    void testChangeLanguageThrowsException() {
        doThrow(new RuntimeException("Mock save error"))
                .when(mockPreferences).savePreference("language-tag", "de-DE");
        preferencesModel.changeLanguage("de-DE");
        assertNull(preferencesModel.getCurrentLanguage());
        verify(mockPreferences).savePreference("language-tag", "de-DE");
    }
}
