package ch.supsi.os.backend.config.writer;

import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.repository.impl.writer.WriterContext;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Scopes;
import org.mockito.Mockito;

public class WriterContextTestModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(WriterContext.class).in(Scopes.SINGLETON);
    }

    @Provides
    IWriterFactory provideWriterFactory() throws RepositoryException {
        IWriterFactory factory = Mockito.mock(IWriterFactory.class);
        WriterStrategy validStrategy = Mockito.mock(WriterStrategy.class);
        Mockito.when(factory.create("valid")).thenReturn(validStrategy);
        Mockito.when(factory.create("error")).thenThrow(new RepositoryException("Factory error"));
        return factory;
    }
}
