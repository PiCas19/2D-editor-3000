package ch.supsi.os.backend.config;

import ch.supsi.os.backend.repository.api.IImageRepository;
import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.impl.FileSystemImageRepository;
import ch.supsi.os.backend.repository.impl.reader.ChainHandler;
import ch.supsi.os.backend.repository.impl.writer.WriterContext;
import com.google.inject.AbstractModule;
import org.mockito.Mockito;

public class FileSystemImageRepositoryTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ChainHandler.class).toInstance(Mockito.mock(ChainHandler.class));
        bind(WriterContext.class).toInstance(Mockito.mock(WriterContext.class));
        bind(IWriterFactory.class).toInstance(Mockito.mock(IWriterFactory.class));
        bind(IImageRepository.class).to(FileSystemImageRepository.class);
    }
}
