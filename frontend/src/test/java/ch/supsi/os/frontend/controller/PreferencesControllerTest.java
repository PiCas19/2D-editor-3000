package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IPreferencesModel;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PreferencesControllerTest {
    private IPreferencesModel mockModel;
    private IInfoBarView mockInfoBarView;
    private ITranslationModel mockTranslationModel;
    private PreferencesController preferencesController;

    @BeforeEach
    void setUp() {
        mockModel = mock(IPreferencesModel.class);
        mockInfoBarView = mock(IInfoBarView.class);
        mockTranslationModel = mock(ITranslationModel.class);
        preferencesController = new PreferencesController(mockModel, mockInfoBarView, mockTranslationModel);
    }

    @Test
    void testChangeLanguage() {
        String newLanguageCode = "fr-FR";
        when(mockTranslationModel.translate("LanguageChanged")).thenReturn("Language changed to %s");

        preferencesController.changeLanguage(newLanguageCode);

        verify(mockModel).changeLanguage(newLanguageCode);
        verify(mockInfoBarView).update("Language changed to fr-FR");
    }

    @Test
    void testLoadPreferences() {
        verify(mockModel, times(1)).loadPreferences();
    }

    @Test
    void testGetCurrentLanguage() {
        String currentLanguage = "en-US";
        when(mockModel.getCurrentLanguage()).thenReturn(currentLanguage);

        String result = preferencesController.getCurrentLanguage();

        assertEquals(currentLanguage, result);
        verify(mockModel).getCurrentLanguage();
    }

    @Test
    void testConstructorCallsLoadPreferences() {
        verify(mockModel, times(1)).loadPreferences();
    }
}
