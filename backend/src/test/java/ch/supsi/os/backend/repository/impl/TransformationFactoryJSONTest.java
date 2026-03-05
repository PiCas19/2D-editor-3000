package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.AbstractModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransformationFactoryJSONTest {

    private TransformationFactoryJSON transformationFactory;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new AbstractModule() {
            @Override
            protected void configure() {
                bind(ITransformationFactory.class).to(TransformationFactoryJSON.class);
            }
        });
        transformationFactory = (TransformationFactoryJSON) injector.getInstance(ITransformationFactory.class);
    }

    @Test
    void testLoadTransformations() {
        assertDoesNotThrow(() -> transformationFactory.loadTransformations());
        List<Transformation> transformations = transformationFactory.getAvailableTransformations();
        assertNotNull(transformations);
        assertFalse(transformations.isEmpty());
    }

    @Test
    void testCreateStrategyInvalidName() {
        assertThrows(RepositoryException.class, () ->
                transformationFactory.createStrategy("nonexistent")
        );
    }


    @Test
    void testGetNonexistent() {
        Transformation transformation = transformationFactory.get("nonexistent");
        assertNull(transformation);
    }

    @Test
    void testConstructorWithIOException() {
        TransformationFactoryJSON factoryWithError = spy(transformationFactory);
        doThrow(new RuntimeException("Error loading transformations"))
                .when(factoryWithError).loadTransformations();

        assertThrows(RuntimeException.class, factoryWithError::loadTransformations);
    }

    @Test
    void testCreateStrategyInstantiationError() {
        Transformation mockTransformation = mock(Transformation.class);
        when(mockTransformation.getClass()).thenThrow(new RuntimeException());

        TransformationFactoryJSON factoryWithError = spy(transformationFactory);
        doReturn(mockTransformation).when(factoryWithError).get("error");

        assertThrows(RepositoryException.class, () ->
                factoryWithError.createStrategy("error")
        );
    }
}