package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.AboutController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.OpenAboutCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class OpenAboutCommandTest {

    private OpenAboutCommand openAboutCommand;
    private AboutController mockAboutController;

    @BeforeEach
    void setUp() {
        mockAboutController = mock(AboutController.class);
        openAboutCommand = new OpenAboutCommand(mockAboutController);
    }

    @Test
    void testExecute() {
        openAboutCommand.execute();

        verify(mockAboutController, times(1)).showAbout();
    }

    @Test
    void testTryToHandleEventWithOpenAboutEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("openAbout");

        openAboutCommand.tryToHandleEvent(mockEvent);

        verify(mockAboutController, times(1)).showAbout();
    }

    @Test
    void testTryToHandleEventWithNonOpenAboutEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("nonOpenAbout");

        openAboutCommand.tryToHandleEvent(mockEvent);

        verify(mockAboutController, never()).showAbout();
    }
}
