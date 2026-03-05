package ch.supsi.os.backend.application;

import ch.supsi.os.backend.config.application.TranslationControllerTestModule;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.wrapper.ResourceBundleAdapter;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ListResourceBundle;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TranslationControllerTest {
    @Inject
    private ITranslationService mockTranslationService;

    @Inject
    private ISerializerService mockSerializerService;

    private TranslationController translationController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new TranslationControllerTestModule());
        injector.injectMembers(this);
        translationController = injector.getInstance(TranslationController.class);
    }

    @Test
    void testSetLanguage() {
        String language = "it-CH";

        translationController.setLanguage(language);
        verify(mockTranslationService).setLanguage(language);
    }

    @Test
    void testTranslate() {
        String key = "Save";
        String expectedTranslation = "Salva";

        when(mockTranslationService.translate(key)).thenReturn(expectedTranslation);
        String result = translationController.translate(key);

        assertEquals(expectedTranslation, result);
    }

    @Test
    void testGetCurrentTranslationsMap() {
        ResourceBundle mockBundle = new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[][] {
                        {"Save", "Salva"},
                        {"Open", "Apri"}
                };
            }
        };
        String expectedJson = "{\"translations\":{\"Save\":\"Salva\",\"Open\":\"Apri\"}}";

        when(mockTranslationService.getCurrentResourceBundle()).thenReturn(mockBundle);
        when(mockSerializerService.serialize(any(ResourceBundleAdapter.class))).thenReturn(expectedJson);

        String result = translationController.getCurrentTranslationsMap();
        assertEquals(expectedJson, result);
    }

    @Test
    void testGetCurrentTranslationsMapWithNullBundle() {
        ResourceBundle mockBundle = null;
        String expectedJson = "{}";

        when(mockTranslationService.getCurrentResourceBundle()).thenReturn(mockBundle);
        when(mockSerializerService.serialize(any(ResourceBundleAdapter.class))).thenReturn(expectedJson);

        String result = translationController.getCurrentTranslationsMap();
        assertEquals(expectedJson, result);
    }
}