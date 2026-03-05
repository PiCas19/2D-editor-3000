package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.PersistenceController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.SaveAsImageCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class SaveAsImageCommandTest {

    private SaveAsImageCommand saveAsImageCommand;
    private PersistenceController mockPersistenceController;

    @BeforeEach
    void setUp() {
        mockPersistenceController = mock(PersistenceController.class);
        saveAsImageCommand = new SaveAsImageCommand(mockPersistenceController);
    }

    @Test
    void testExecute() {
        saveAsImageCommand.execute();

        verify(mockPersistenceController, times(1)).saveAs();
    }

    @Test
    void testTryToHandleEventWithSaveAsButtonEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("saveAsButton");

        saveAsImageCommand.tryToHandleEvent(mockEvent);

        verify(mockPersistenceController, times(1)).saveAs();
    }

    @Test
    void testTryToHandleEventWithNonSaveAsButtonEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("nonSaveAsButton");

        saveAsImageCommand.tryToHandleEvent(mockEvent);

        verify(mockPersistenceController, never()).saveAs();
    }
}
