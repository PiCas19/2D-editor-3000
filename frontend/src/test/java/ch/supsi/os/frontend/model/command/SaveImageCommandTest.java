package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.PersistenceController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.SaveImageCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class SaveImageCommandTest {

    private SaveImageCommand saveImageCommand;
    private PersistenceController mockPersistenceController;

    @BeforeEach
    void setUp() {
        mockPersistenceController = mock(PersistenceController.class);
        saveImageCommand = new SaveImageCommand(mockPersistenceController);
    }

    @Test
    void testExecute() {
        saveImageCommand.execute();

        verify(mockPersistenceController, times(1)).save();
    }

    @Test
    void testTryToHandleEventWithSaveButtonEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("saveButton");

        saveImageCommand.tryToHandleEvent(mockEvent);

        verify(mockPersistenceController, times(1)).save();
    }

    @Test
    void testTryToHandleEventWithNonSaveButtonEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("nonSaveButton");

        saveImageCommand.tryToHandleEvent(mockEvent);

        verify(mockPersistenceController, never()).save();
    }
}
