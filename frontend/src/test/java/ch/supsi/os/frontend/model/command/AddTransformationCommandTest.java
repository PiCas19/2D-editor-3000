package ch.supsi.os.frontend.model.command;

import ch.supsi.os.backend.application.TransformationController;
import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.AddTransformationCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

class AddTransformationCommandTest {

    private AddTransformationCommand command;
    private PipelineController mockPipelineController;
    private TransformationController mockTransformationController;

    @BeforeEach
    void setUp() {
        mockPipelineController = mock(PipelineController.class);
        mockTransformationController = mock(TransformationController.class);
        command = new AddTransformationCommand(mockPipelineController, mockTransformationController);
    }

    @Test
    void testTryToHandleEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("testTransformation");
        when(mockTransformationController.getAvailableTransformations())
                .thenReturn(List.of("testTransformation").toString());

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController).addTransformation("testTransformation");
    }

    @Test
    void testTryToHandleEventWithValidTransformation() {
        String validTransformation = "rotate_clockwise";

        when(mockTransformationController.getAvailableTransformations())
                .thenReturn(List.of("rotate_clockwise", "flip_horizontal").toString());

        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn(validTransformation);

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController).addTransformation(validTransformation);
    }

    @Test
    void testTryToHandleEventWithInvalidTransformation() {
        String invalidTransformation = "invalidTransformation";

        when(mockTransformationController.getAvailableTransformations())
                .thenReturn(List.of("rotate_clockwise", "flip_horizontal").toString());

        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn(invalidTransformation);

        command.tryToHandleEvent(mockEvent);

        verify(mockPipelineController, never()).addTransformation(any());
    }
}
