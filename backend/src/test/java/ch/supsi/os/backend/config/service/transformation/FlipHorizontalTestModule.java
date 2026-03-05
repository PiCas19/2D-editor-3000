package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.impl.transformation.FlipHorizontal;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Scopes;
import org.mockito.Mockito;

public class FlipHorizontalTestModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(FlipHorizontal.class).in(Scopes.SINGLETON);
    }

    @Provides
    ISerializerVisitor provideSerializerVisitor() {
        return Mockito.mock(ISerializerVisitor.class);
    }
}
