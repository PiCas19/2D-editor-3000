package ch.supsi.os.backend.application;

import ch.supsi.os.backend.config.application.PreferencesControllerTestModule;
import ch.supsi.os.backend.service.api.IPreferenceService;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class PreferencesControllerTest {
    @Inject
    private IPreferenceService mockPreferenceService;

    private PreferencesController preferencesController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new PreferencesControllerTestModule());
        injector.injectMembers(this);
        preferencesController = injector.getInstance(PreferencesController.class);
    }

    @Test
    void testGetPreference() {
        String key = "language";
        String expectedValue = "en-US";

        when(mockPreferenceService.getPreference(key)).thenReturn(expectedValue);

        String result = preferencesController.getPreference(key);

        assertEquals(expectedValue, result);
        verify(mockPreferenceService).getPreference(key);
    }

    @Test
    void testGetPreferenceReturnsNull() {
        String key = "non_existent_key";

        when(mockPreferenceService.getPreference(key)).thenReturn(null);

        String result = preferencesController.getPreference(key);

        assertNull(result);
        verify(mockPreferenceService).getPreference(key);
    }

    @Test
    void testSavePreference() {
        String key = "theme";
        String value = "dark";

        doNothing().when(mockPreferenceService).savePreference(key, value);

        preferencesController.savePreference(key, value);

        verify(mockPreferenceService).savePreference(key, value);
    }
}