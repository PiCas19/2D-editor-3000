package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.LifecycleController;
import ch.supsi.os.frontend.controller.PreferencesController;
import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.ChangeLanguageCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

class ChangeLanguageCommandTest {

    private ChangeLanguageCommand command;
    private PreferencesController mockPreferencesController;
    private LifecycleController mockLifecycleController;
    private TranslationController mockTranslationController;

    @BeforeEach
    void setUp() {
        mockPreferencesController = mock(PreferencesController.class);
        mockLifecycleController = mock(LifecycleController.class);
        mockTranslationController = mock(TranslationController.class);
        command = new ChangeLanguageCommand(mockPreferencesController, mockLifecycleController, mockTranslationController);
    }

    @Test
    void testExecute() {
        String languageCode = "en-US";

        try {
            var languageCodeField = ChangeLanguageCommand.class.getDeclaredField("languageCode");
            languageCodeField.setAccessible(true);
            languageCodeField.set(command, languageCode);
        } catch (Exception e) {
            fail("Failed to set languageCode field: " + e.getMessage());
        }

        command.execute();

        verify(mockPreferencesController).changeLanguage(languageCode);
        verify(mockLifecycleController).requestRestartForLanguage();
    }

    @Test
    void testTryToHandleEventWithValidLanguages() {
        String[] validLanguages = {"it-CH", "fr-CH", "de-CH", "en-US"};

        for (String language : validLanguages) {
            IEvent mockEvent = mock(IEvent.class);
            when(mockEvent.getName()).thenReturn(language);

            command.tryToHandleEvent(mockEvent);

            verify(mockPreferencesController).changeLanguage(language);
            verify(mockLifecycleController).requestRestartForLanguage();

            reset(mockPreferencesController, mockLifecycleController);
        }
    }

    @Test
    void testTryToHandleEventWithInvalidLanguage() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("es-ES");

        command.tryToHandleEvent(mockEvent);

        verify(mockPreferencesController, never()).changeLanguage(any());
        verify(mockLifecycleController, never()).requestRestartForLanguage();
    }
}
