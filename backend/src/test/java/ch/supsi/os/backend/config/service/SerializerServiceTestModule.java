package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.impl.SerializerService;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.mockito.Mockito;

public class SerializerServiceTestModule extends AbstractModule {
    @Override
    protected void configure() {
        ISerializerVisitor visitorMock = Mockito.mock(ISerializerVisitor.class);
        bind(ISerializerVisitor.class).toInstance(visitorMock);
        bind(ISerializerService.class).to(SerializerService.class).in(Scopes.SINGLETON);
    }
}
