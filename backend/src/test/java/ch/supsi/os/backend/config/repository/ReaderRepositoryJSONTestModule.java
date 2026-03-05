package ch.supsi.os.backend.config.repository;

import ch.supsi.os.backend.repository.api.IReaderRepository;
import ch.supsi.os.backend.repository.impl.ReaderRepositoryJSON;
import com.google.inject.AbstractModule;

public class ReaderRepositoryJSONTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IReaderRepository.class).to(ReaderRepositoryJSON.class);
    }
}
