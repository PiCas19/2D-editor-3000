package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.TransformationController;
import ch.supsi.os.frontend.controller.*;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import ch.supsi.os.frontend.model.impl.EventDispatcher;
import ch.supsi.os.frontend.model.impl.command.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;

import static org.mockito.Mockito.*;

class EventDispatcherTest {
    private Injector mockInjector;
    private EventDispatcher eventDispatcher;

    private ImageController mockImageController;
    private PipelineController mockPipelineController;
    private TransformationController mockTransformationController;
    private PreferencesController mockPreferencesController;
    private LifecycleController mockLifecycleController;
    private TranslationController mockTranslationController;
    private AboutController mockAboutController;
    private PersistenceController mockPersistenceController;
    private HistoryController mockHistoryController;

    @BeforeEach
    void setUp() {
        mockInjector = Mockito.mock(Injector.class);

        // Creo tutti i mock dei controller
        mockImageController = Mockito.mock(ImageController.class);
        mockPipelineController = Mockito.mock(PipelineController.class);
        mockTransformationController = Mockito.mock(TransformationController.class);
        mockPreferencesController = Mockito.mock(PreferencesController.class);
        mockLifecycleController = Mockito.mock(LifecycleController.class);
        mockTranslationController = Mockito.mock(TranslationController.class);
        mockAboutController = Mockito.mock(AboutController.class);
        mockPersistenceController = Mockito.mock(PersistenceController.class);
        mockHistoryController = Mockito.mock(HistoryController.class);

        when(mockTransformationController.getAvailableTransformations())
                .thenReturn(Collections.singletonList("TestTransformation").toString());

        mockCommandInstances();

        eventDispatcher = new EventDispatcher(mockInjector);
    }

    private void mockCommandInstances() {
        when(mockInjector.getInstance(OpenImageCommand.class))
                .thenReturn(new OpenImageCommand(mockImageController));

        when(mockInjector.getInstance(ExecutePipelineCommand.class))
                .thenReturn(new ExecutePipelineCommand(mockPipelineController));

        when(mockInjector.getInstance(ClearPipelineCommand.class))
                .thenReturn(new ClearPipelineCommand(mockPipelineController));

        when(mockInjector.getInstance(AddTransformationCommand.class))
                .thenReturn(new AddTransformationCommand(
                        mockPipelineController,
                        mockTransformationController
                ));

        when(mockInjector.getInstance(ChangeLanguageCommand.class))
                .thenReturn(new ChangeLanguageCommand(
                        mockPreferencesController,
                        mockLifecycleController,
                        mockTranslationController
                ));

        when(mockInjector.getInstance(OpenAboutCommand.class))
                .thenReturn(new OpenAboutCommand(mockAboutController));

        when(mockInjector.getInstance(SaveAsImageCommand.class))
                .thenReturn(new SaveAsImageCommand(mockPersistenceController));

        when(mockInjector.getInstance(SaveImageCommand.class))
                .thenReturn(new SaveImageCommand(mockPersistenceController));

        when(mockInjector.getInstance(ExitCommand.class))
                .thenReturn(new ExitCommand(mockLifecycleController));

        when(mockInjector.getInstance(ClearHistoryCommand.class))
                .thenReturn(new ClearHistoryCommand(mockHistoryController));
    }

    @Test
    void testRegisterListener() {
        IEventListener mockListener = Mockito.mock(IEventListener.class);
        eventDispatcher.registerListener(mockListener);
    }

    @Test
    void testDispatchEvent() throws JsonProcessingException {
        IEvent mockEvent = Mockito.mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("TestEvent");

        IEventListener mockListener1 = Mockito.mock(IEventListener.class);
        IEventListener mockListener2 = Mockito.mock(IEventListener.class);

        eventDispatcher.registerListener(mockListener1);
        eventDispatcher.registerListener(mockListener2);

        eventDispatcher.dispatchEvent(mockEvent);

        verify(mockListener1).tryToHandleEvent(mockEvent);
        verify(mockListener2).tryToHandleEvent(mockEvent);
    }

    @Test
    void testDispatchEventWithJsonProcessingException() throws JsonProcessingException {
        IEvent mockEvent = Mockito.mock(IEvent.class);
        when(mockEvent.getName()).thenReturn("TestEvent");

        IEventListener mockListener = Mockito.mock(IEventListener.class);
        doThrow(new JsonProcessingException("Test exception") {}).when(mockListener).tryToHandleEvent(mockEvent);

        eventDispatcher.registerListener(mockListener);
        eventDispatcher.dispatchEvent(mockEvent);

        verify(mockListener).tryToHandleEvent(mockEvent);
    }
}