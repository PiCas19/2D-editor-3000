package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.config.service.PipelineServiceTestModule;
import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.api.IPipelineService;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pipeline;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import ch.supsi.os.backend.service.impl.transformation.TransformationStrategy;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PipelineServiceTest {

    @Inject
    private IPipelineService pipelineService;

    @Inject
    private ITransformationFactory factoryMock;

    @Inject
    private Pipeline pipeline;

    private TransformationStrategy strategyMock;
    private Transformation transformationMock;
    private Image imageMock;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new PipelineServiceTestModule());
        injector.injectMembers(this);

        strategyMock = Mockito.mock(TransformationStrategy.class);
        transformationMock = Mockito.mock(Transformation.class);
        imageMock = Mockito.mock(Image.class);

        when(transformationMock.getTranslationKey()).thenReturn("validTransformationKey");
        when(factoryMock.get("validTransformationKey")).thenReturn(transformationMock);
    }

    @Test
    void testExecuteSuccess() throws Exception {
        when(factoryMock.createStrategy("validTransformation")).thenReturn(transformationMock);
        pipelineService.addTransformation("validTransformation");

        List<Transformation> result = pipelineService.execute(imageMock);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(transformationMock, times(1)).execute(imageMock);
    }

    @Test
    void testAddTransformationSuccess() throws Exception {
        when(factoryMock.createStrategy("anotherValidTransformation")).thenReturn(transformationMock);
        pipelineService.addTransformation("anotherValidTransformation");
    }

    @Test
    void testAddTransformationRepositoryException() throws Exception {
        when(factoryMock.createStrategy("invalidTransformation")).thenThrow(new RepositoryException("Error"));
        assertThrows(RepositoryException.class, () -> pipelineService.addTransformation("invalidTransformation"));
    }

    @Test
    void testClear() throws Exception {
        when(factoryMock.createStrategy("validTransformation")).thenReturn(transformationMock);
        pipelineService.addTransformation("validTransformation");
        pipelineService.clear();
        List<Transformation> result = pipelineService.execute(imageMock);
        assertTrue(result.isEmpty());
    }
}
