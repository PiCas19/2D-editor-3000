package ch.supsi.os.backend.application;

import ch.supsi.os.backend.config.application.TransformationControllerTestModule;
import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TransformationControllerTest {
    @Inject
    private ITransformationFactory mockTransformationFactory;

    @Inject
    private ISerializerService mockSerializerService;

    private TransformationController transformationController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new TransformationControllerTestModule());
        injector.injectMembers(this);
        transformationController = injector.getInstance(TransformationController.class);
    }

    @Test
    void testGetAvailableTransformations() {
        List<Transformation> transformations = new ArrayList<>();
        transformations.add(new Transformation("flip_horizontal", "flip", "path.to.Flip") {
            @Override
            public void execute(Image image) {}
            @Override
            public String getTranslationKey() {
                return "flip_horizontal";
            }
        });

        String expectedJson = "{\"transformations\":[{\"type\":\"flip\",\"translationKey\":\"flip_horizontal\"}]}";

        when(mockTransformationFactory.getAvailableTransformations()).thenReturn(transformations);
        when(mockSerializerService.serialize(any(TransformationList.class))).thenReturn(expectedJson);

        String result = transformationController.getAvailableTransformations();

        assertNotNull(result);
        assertEquals(expectedJson, result);
        verify(mockTransformationFactory).getAvailableTransformations();
        verify(mockSerializerService).serialize(any(TransformationList.class));
    }

    @Test
    void testGetAvailableTransformationsEmpty() {
        List<Transformation> emptyTransformations = new ArrayList<>();
        String expectedJson = "{\"transformations\":[]}";

        when(mockTransformationFactory.getAvailableTransformations()).thenReturn(emptyTransformations);
        when(mockSerializerService.serialize(any(TransformationList.class))).thenReturn(expectedJson);

        String result = transformationController.getAvailableTransformations();

        assertNotNull(result);
        assertEquals(expectedJson, result);
        verify(mockTransformationFactory).getAvailableTransformations();
        verify(mockSerializerService).serialize(any(TransformationList.class));
    }
}