package ch.supsi.os.frontend.model.command;

import ch.supsi.os.frontend.controller.ImageController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.command.OpenImageCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class OpenImageCommandTest {

    private OpenImageCommand openImageCommand;
    private ImageController mockImageController;

    @BeforeEach
    void setUp() {
        mockImageController = mock(ImageController.class);
        openImageCommand = new OpenImageCommand(mockImageController);
    }

    @Test
    void testExecute() {
        openImageCommand.execute();

        verify(mockImageController, times(1)).openImage();
    }

    @Test
    void testTryToHandleEventWithOpenImageEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("openImage");

        openImageCommand.tryToHandleEvent(mockEvent);

        verify(mockImageController, times(1)).openImage();
    }

    @Test
    void testTryToHandleEventWithNonOpenImageEvent() {
        IEvent mockEvent = mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("nonOpenImage");

        openImageCommand.tryToHandleEvent(mockEvent);

        verify(mockImageController, never()).openImage();
    }
}
