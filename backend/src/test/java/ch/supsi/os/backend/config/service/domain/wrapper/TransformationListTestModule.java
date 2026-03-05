package ch.supsi.os.backend.config.service.domain.wrapper;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.mock;

public class TransformationListTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ISerializerVisitor.class).toInstance(mock(ISerializerVisitor.class));
    }

    @Provides
    @Singleton
    List<Transformation> provideTransformations() {
        return Arrays.asList(
                mock(Transformation.class),
                mock(Transformation.class)
        );
    }
}