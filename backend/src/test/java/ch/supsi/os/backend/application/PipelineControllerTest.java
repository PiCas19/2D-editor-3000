package ch.supsi.os.backend.application;

import ch.supsi.os.backend.config.application.PipelineControllerTestModule;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.IPipelineService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pipeline;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.exception.ServiceException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PipelineControllerTest {
    @Inject
    private IPipelineService mockPipelineService;

    @Inject
    private ISerializerService mockSerializerService;

    @Inject
    private IImageService mockImageService;

    @Inject
    private ITranslationService mockTranslationService;

    private PipelineController pipelineController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new PipelineControllerTestModule());
        injector.injectMembers(this);
        pipelineController = injector.getInstance(PipelineController.class);
    }

    @Test
    void testAddTransformationSuccess() throws RepositoryException {
        pipelineController.addTransformation("rotate_clockwise");
        verify(mockPipelineService).addTransformation("rotate_clockwise");
    }

    @Test
    void testAddTransformationWithRepositoryException() throws RepositoryException {
        doThrow(new RepositoryException("Transformation not found"))
                .when(mockPipelineService).addTransformation("invalid_transformation");
        pipelineController.addTransformation("invalid_transformation");
        verify(mockPipelineService).addTransformation("invalid_transformation");
    }

    @Test
    void testClearPipeline() {
        pipelineController.clearPipeline();
        verify(mockPipelineService).clear();
    }

    @Test
    void testExecutePipelineNoImageLoaded() {
        when(mockImageService.imageExists()).thenReturn(false);
        when(mockTranslationService.translate("NoImageLoaded")).thenReturn("No image loaded");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"No image loaded\"}");

        String result = pipelineController.executePipeline();

        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockTranslationService).translate("NoImageLoaded");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
        verifyNoMoreInteractions(mockPipelineService);
    }

    @Test
    void testExecutePipelineEmptyPipeline() {
        Pipeline mockPipeline = mock(Pipeline.class);
        when(mockImageService.imageExists()).thenReturn(true);
        when(mockPipelineService.getCurrentPipeline()).thenReturn(mockPipeline);
        when(mockPipeline.isEmpty()).thenReturn(true);
        when(mockTranslationService.translate("NoTransformationsInPipeline"))
                .thenReturn("No transformations in pipeline");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"No transformations in pipeline\"}");

        String result = pipelineController.executePipeline();

        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockPipelineService, atLeastOnce()).getCurrentPipeline();
        verify(mockTranslationService).translate("NoTransformationsInPipeline");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testExecutePipelineSuccess() throws ServiceException {
        Image mockImage = mock(Image.class);
        List<Transformation> transformations = new ArrayList<>();
        transformations.add(mock(Transformation.class));
        Pipeline mockPipeline = mock(Pipeline.class);

        when(mockImageService.imageExists()).thenReturn(true);
        when(mockPipelineService.getCurrentPipeline()).thenReturn(mockPipeline);
        when(mockPipeline.isEmpty()).thenReturn(false);
        when(mockImageService.get()).thenReturn(mockImage);
        when(mockPipelineService.execute(mockImage)).thenReturn(transformations);
        when(mockSerializerService.serialize(any(TransformationList.class))).thenReturn("[{\"type\":\"rotate\"}]");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":true,\"args\":\"[{\\\"type\\\":\\\"rotate\\\"}]\"}");

        String result = pipelineController.executePipeline();

        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockPipelineService, atLeastOnce()).getCurrentPipeline();
        verify(mockImageService).get();
        verify(mockPipelineService).execute(mockImage);
        verify(mockSerializerService).serialize(any(TransformationList.class));
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testExecutePipelineWithServiceException() throws ServiceException {
        Pipeline mockPipeline = mock(Pipeline.class);

        when(mockImageService.imageExists()).thenReturn(true);
        when(mockPipelineService.getCurrentPipeline()).thenReturn(mockPipeline);
        when(mockPipeline.isEmpty()).thenReturn(false);
        when(mockImageService.get()).thenReturn(mock(Image.class));
        when(mockPipelineService.execute(any(Image.class))).thenThrow(new ServiceException("Execution failed"));
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"Execution failed\"}");

        String result = pipelineController.executePipeline();

        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockPipelineService, atLeastOnce()).getCurrentPipeline();
        verify(mockImageService).get();
        verify(mockPipelineService).execute(any(Image.class));
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }
}