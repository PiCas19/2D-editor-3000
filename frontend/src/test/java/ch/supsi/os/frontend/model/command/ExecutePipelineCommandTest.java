package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.ExecutePipelineCommand;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ExecutePipelineCommandTest {

    private ExecutePipelineCommand command;
    private PipelineController mockPipelineController;

    @BeforeEach
    void setUp() {
        mockPipelineController = mock(PipelineController.class);
        command = new ExecutePipelineCommand(mockPipelineController);
    }

    @Test
    void testExecute() throws JsonProcessingException {
        command.execute();

        verify(mockPipelineController).executePipeline();
    }

    @Test
    void testTryToHandleEventWithExecutePipelineEvent() throws JsonProcessingException {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("executePipeline");

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController).executePipeline();
    }

    @Test
    void testTryToHandleEventWithDifferentEvent() throws JsonProcessingException {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("differentEvent");

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController, never()).executePipeline();
    }

}
