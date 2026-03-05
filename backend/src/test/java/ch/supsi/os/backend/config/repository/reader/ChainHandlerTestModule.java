package ch.supsi.os.backend.config.repository.reader;

import ch.supsi.os.backend.repository.api.IReaderRepository;
import com.google.inject.AbstractModule;

public class ChainHandlerTestModule extends AbstractModule {

    private final IReaderRepository mockedRepository;

    public ChainHandlerTestModule(IReaderRepository mockedRepository) {
        this.mockedRepository = mockedRepository;
    }

    @Override
    protected void configure() {
        bind(IReaderRepository.class).toInstance(mockedRepository);
    }
}