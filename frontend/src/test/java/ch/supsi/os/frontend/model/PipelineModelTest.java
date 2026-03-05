package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.PipelineController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.PipelineModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.PipelineObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class PipelineModelTest {

    private PipelineController mockPipelineController;
    private PipelineModel pipelineModel;

    @BeforeEach
    void setUp() {
        mockPipelineController = mock(PipelineController.class);
        pipelineModel = new PipelineModel(mockPipelineController);
    }

    @Test
    void testAddTransformation() {
        PipelineObserver mockObserver = mock(PipelineObserver.class);
        pipelineModel.addObserver(mockObserver);

        pipelineModel.addTransformation("rotate_clockwise");

        verify(mockPipelineController).addTransformation("rotate_clockwise");

        ArgumentCaptor<IEvent> eventCaptor = ArgumentCaptor.forClass(IEvent.class);
        verify(mockObserver).onPipelineUpdate(eventCaptor.capture());
        IEvent capturedEvent = eventCaptor.getValue();

        assertEquals("transformation_added", capturedEvent.getName());
        assertEquals("rotate_clockwise", capturedEvent.getArgs());
    }

    @Test
    void testClearPipeline() {
        PipelineObserver mockObserver = mock(PipelineObserver.class);
        pipelineModel.addObserver(mockObserver);

        pipelineModel.clearPipeline();

        verify(mockPipelineController).clearPipeline();

        ArgumentCaptor<IEvent> eventCaptor = ArgumentCaptor.forClass(IEvent.class);
        verify(mockObserver).onPipelineUpdate(eventCaptor.capture());
        IEvent capturedEvent = eventCaptor.getValue();

        assertEquals("pipeline_cleared", capturedEvent.getName());
        assertNull(capturedEvent.getArgs());
    }

    @Test
    void testExecutePipeline() {
        when(mockPipelineController.executePipeline()).thenReturn("Execution result");

        String result = pipelineModel.executePipeline();
        verify(mockPipelineController).executePipeline();
        assertEquals("Execution result", result);
    }

    @Test
    void testAddObserver() {
        PipelineObserver observer1 = mock(PipelineObserver.class);
        PipelineObserver observer2 = mock(PipelineObserver.class);

        pipelineModel.addObserver(observer1);
        pipelineModel.addObserver(observer1); // Add the same observer again
        pipelineModel.addObserver(observer2);

        pipelineModel.notifyObservers(new Event("test_event", "test_args"));

        verify(observer1, times(1)).onPipelineUpdate(any()); // Called once despite being added twice
        verify(observer2, times(1)).onPipelineUpdate(any());
    }

    @Test
    void testNotifyObservers() {
        PipelineObserver observer1 = mock(PipelineObserver.class);
        PipelineObserver observer2 = mock(PipelineObserver.class);

        pipelineModel.addObserver(observer1);
        pipelineModel.addObserver(observer2);

        IEvent testEvent = new Event("test_event", "test_args");
        pipelineModel.notifyObservers(testEvent);

        verify(observer1).onPipelineUpdate(testEvent);
        verify(observer2).onPipelineUpdate(testEvent);
    }

    @Test
    void testNotifyPipelineCleaning() {
        PipelineObserver observer = mock(PipelineObserver.class);
        pipelineModel.addObserver(observer);

        pipelineModel.notifyPipelineCleaning();

        ArgumentCaptor<IEvent> eventCaptor = ArgumentCaptor.forClass(IEvent.class);
        verify(observer).onPipelineUpdate(eventCaptor.capture());
        assertEquals("pipeline_cleared", eventCaptor.getValue().getName());
        assertNull(eventCaptor.getValue().getArgs());
    }

    @Test
    void testNotifyPipelineExecution() {
        PipelineObserver observer = mock(PipelineObserver.class);
        pipelineModel.addObserver(observer);

        List<Transformation> transformations = List.of(
                new Transformation("rotate_clockwise", "GEOMETRIC"),
                new Transformation("flip_horizontal", "GEOMETRIC")
        );

        pipelineModel.notifyPipelineExecution(transformations);

        ArgumentCaptor<IEvent> eventCaptor = ArgumentCaptor.forClass(IEvent.class);
        verify(observer).onPipelineUpdate(eventCaptor.capture());

        IEvent capturedEvent = eventCaptor.getValue();
        assertEquals("pipeline_executed", capturedEvent.getName());
        assertEquals("rotate_clockwise flip_horizontal ", capturedEvent.getArgs());
    }

    @Test
    void testNotifyNewTransformation() {
        PipelineObserver observer = mock(PipelineObserver.class);
        pipelineModel.addObserver(observer);

        pipelineModel.notifyNewTransformation("flip_vertical");

        ArgumentCaptor<IEvent> eventCaptor = ArgumentCaptor.forClass(IEvent.class);
        verify(observer).onPipelineUpdate(eventCaptor.capture());

        IEvent capturedEvent = eventCaptor.getValue();
        assertEquals("transformation_added", capturedEvent.getName());
        assertEquals("flip_vertical", capturedEvent.getArgs());
    }
}
