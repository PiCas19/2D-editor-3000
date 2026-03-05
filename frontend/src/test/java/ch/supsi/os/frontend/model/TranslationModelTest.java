package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.TranslationController;
import ch.supsi.os.frontend.model.impl.TranslationModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TranslationModelTest {

    private TranslationController mockTranslationController;
    private TranslationModel translationModel;

    @BeforeEach
    void setUp() {
        mockTranslationController = Mockito.mock(TranslationController.class);
        translationModel = new TranslationModel(mockTranslationController);
    }

    @Test
    void testTranslate() {
        when(mockTranslationController.translate("hello")).thenReturn("ciao");

        String result = translationModel.translate("hello");

        verify(mockTranslationController).translate("hello");
        assertEquals("ciao", result);
    }

    @Test
    void testGetCurrentTranslationsMap() {
        when(mockTranslationController.getCurrentTranslationsMap()).thenReturn("{\"en\":\"Hello\"}");

        String result = translationModel.getCurrentTranslationsMap();

        verify(mockTranslationController).getCurrentTranslationsMap();
        assertEquals("{\"en\":\"Hello\"}", result);
    }
}
