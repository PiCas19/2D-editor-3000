package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.TransformationController;
import ch.supsi.os.frontend.model.impl.TransformationModel;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.TransformationObserver;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class TransformationModelTest {

    private IDeserializer mockDeserializer;
    private TransformationController mockController;
    private TransformationModel transformationModel;

    @BeforeEach
    void setUp() {
        mockDeserializer = mock(IDeserializer.class);
        mockController = mock(TransformationController.class);
        transformationModel = new TransformationModel(mockDeserializer, mockController);
    }

    @Test
    void testAddObserverPreventsDuplicates() {
        TransformationObserver observer1 = mock(TransformationObserver.class);
        TransformationObserver observer2 = mock(TransformationObserver.class);

        transformationModel.addObserver(observer1);
        transformationModel.addObserver(observer1); // attempt duplicate
        transformationModel.addObserver(observer2);

        // Trigger observer notification indirectly
        when(mockController.getAvailableTransformations()).thenReturn("anyString");
        transformationModel.loadTransformationList();

        // Capture observer updates
        verify(observer1, times(1)).onTransformationsUpdate(anyList());
        verify(observer2, times(1)).onTransformationsUpdate(anyList());
    }

    @Test
    void testLoadTransformationListSuccess() throws JsonProcessingException {
        TransformationObserver mockObserver = mock(TransformationObserver.class);
        transformationModel.addObserver(mockObserver);

        String jsonTransformations = """
            {
              "transformations": [
                {"translationKey": "rotate_clockwise", "type": "GEOMETRIC"},
                {"translationKey": "negative", "type": "COLOR_FILTER"}
              ]
            }
        """;
        List<Transformation> mockList = List.of(
                new Transformation("rotate_clockwise", "GEOMETRIC"),
                new Transformation("negative", "COLOR_FILTER")
        );

        when(mockController.getAvailableTransformations()).thenReturn(jsonTransformations);
        when(mockDeserializer.toTransformationList(jsonTransformations)).thenReturn(mockList);

        transformationModel.loadTransformationList();

        ArgumentCaptor<List<Transformation>> captor = ArgumentCaptor.forClass(List.class);
        verify(mockObserver).onTransformationsUpdate(captor.capture());

        List<Transformation> capturedList = captor.getValue();
        assertEquals(2, capturedList.size());
        assertEquals("rotate_clockwise", capturedList.get(0).getTranslationKey());
        assertEquals("negative", capturedList.get(1).getTranslationKey());
    }

    @Test
    void testLoadTransformationListHandlesException() throws JsonProcessingException {
        TransformationObserver mockObserver = mock(TransformationObserver.class);
        transformationModel.addObserver(mockObserver);

        when(mockController.getAvailableTransformations()).thenReturn("invalid_json");
        when(mockDeserializer.toTransformationList("invalid_json"))
                .thenThrow(new JsonProcessingException("Mock exception") {});

        transformationModel.loadTransformationList();

        verify(mockObserver, never()).onTransformationsUpdate(anyList());
    }

    @Test
    void testConstructor() {
        assertNotNull(transformationModel);
    }
}
