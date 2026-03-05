package ch.supsi.os.backend.config.service.domain;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import com.google.inject.AbstractModule;

import static org.mockito.Mockito.mock;

public class ImageTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ISerializerVisitor.class).toInstance(mock(ISerializerVisitor.class));
    }
}