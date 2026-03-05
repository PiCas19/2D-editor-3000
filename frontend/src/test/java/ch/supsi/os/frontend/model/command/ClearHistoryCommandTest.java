package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.HistoryController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.ClearHistoryCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ClearHistoryCommandTest {

    private ClearHistoryCommand command;
    private HistoryController mockHistoryController;

    @BeforeEach
    void setUp() {
        mockHistoryController = mock(HistoryController.class);
        command = new ClearHistoryCommand(mockHistoryController);
    }

    @Test
    void testExecute() {
        command.execute();

        verify(mockHistoryController).clear();
    }

    @Test
    void testTryToHandleEventWithClearHistoryEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("clearHistory");

        command.tryToHandleEvent(mockEvent);

        verify(mockHistoryController).clear();
    }

    @Test
    void testTryToHandleEventWithDifferentEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("differentEvent");

        command.tryToHandleEvent(mockEvent);

        verify(mockHistoryController, never()).clear();
    }
}
