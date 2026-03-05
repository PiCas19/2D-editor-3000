package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.ClearPipelineCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ClearPipelineCommandTest {

    private ClearPipelineCommand command;
    private PipelineController mockPipelineController;

    @BeforeEach
    void setUp() {
        mockPipelineController = mock(PipelineController.class);
        command = new ClearPipelineCommand(mockPipelineController);
    }

    @Test
    void testExecute() {
        command.execute();

        verify(mockPipelineController).clearPipeline();
    }

    @Test
    void testTryToHandleEventWithClearPipelineEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("clearPipeline");

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController).clearPipeline();
    }

    @Test
    void testTryToHandleEventWithDifferentEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("differentEvent");

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController, never()).clearPipeline();
    }
}
