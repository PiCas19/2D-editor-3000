package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ListResourceBundle;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TranslationControllerTest {

    @Mock
    private ITranslationModel translationModel;

    @Mock
    private IDeserializer deserializer;

    @InjectMocks
    private TranslationController translationController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testTranslate_ShouldReturnTranslationFromModel() {
        String key = "greeting";
        String expectedTranslation = "Hello";
        when(translationModel.translate(key)).thenReturn(expectedTranslation);

        String actualTranslation = translationController.translate(key);

        assertEquals(expectedTranslation, actualTranslation);
        verify(translationModel, times(1)).translate(key);
        verifyNoMoreInteractions(translationModel, deserializer);
    }

    @Test
    void testTranslate_ShouldReturnNullWhenModelReturnsNull() {
        String key = "unknownKey";
        when(translationModel.translate(key)).thenReturn(null);

        String actualTranslation = translationController.translate(key);

        assertNull(actualTranslation);
        verify(translationModel, times(1)).translate(key);
        verifyNoMoreInteractions(translationModel, deserializer);
    }

    @Test
    void testGetCurrentResourceBundle_ShouldReturnResourceBundle() throws JsonProcessingException {
        String translationsMap = "{\"greeting\":\"Hello\", \"farewell\":\"Goodbye\"}";

        ResourceBundle mockBundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][]{
                        {"greeting", "Hello"},
                        {"farewell", "Goodbye"}
                };
            }
        };

        when(translationModel.getCurrentTranslationsMap()).thenReturn(translationsMap);
        when(deserializer.toResourceBundle(translationsMap)).thenReturn(mockBundle);

        ResourceBundle actualBundle = translationController.getCurrentResourceBundle();

        assertEquals(mockBundle, actualBundle);
        verify(translationModel, times(1)).getCurrentTranslationsMap();
        verify(deserializer, times(1)).toResourceBundle(translationsMap);
        verifyNoMoreInteractions(translationModel, deserializer);
    }

    @Test
    void testGetCurrentResourceBundle_ShouldThrowJsonProcessingException() throws JsonProcessingException {
        String translationsMap = "invalid_json";
        when(translationModel.getCurrentTranslationsMap()).thenReturn(translationsMap);
        when(deserializer.toResourceBundle(translationsMap)).thenThrow(new JsonProcessingException("Invalid JSON") {});

        assertThrows(JsonProcessingException.class, () -> {
            translationController.getCurrentResourceBundle();
        });
        verify(translationModel, times(1)).getCurrentTranslationsMap();
        verify(deserializer, times(1)).toResourceBundle(translationsMap);
        verifyNoMoreInteractions(translationModel, deserializer);
    }
}
