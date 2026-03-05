package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.LifecycleController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.ExitCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ExitCommandTest {

    private ExitCommand exitCommand;
    private LifecycleController mockLifecycleController;

    @BeforeEach
    void setUp() {
        mockLifecycleController = mock(LifecycleController.class);
        exitCommand = new ExitCommand(mockLifecycleController);
    }

    @Test
    void testExecute() {
        exitCommand.execute();

        verify(mockLifecycleController, times(1)).requestExit();
    }

    @Test
    void testTryToHandleEventWithExitEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("exit");

        exitCommand.tryToHandleEvent(mockEvent);

        verify(mockLifecycleController, times(1)).requestExit();
    }

    @Test
    void testTryToHandleEventWithNonExitEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("nonExit");

        exitCommand.tryToHandleEvent(mockEvent);

        verify(mockLifecycleController, never()).requestExit();
    }
}
