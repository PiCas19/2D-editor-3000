package ch.supsi.os.backend.config.repository;

import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.impl.WriterFactoryJSON;
import com.google.inject.AbstractModule;

public class WriterFactoryJSONTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IWriterFactory.class).to(WriterFactoryJSON.class);
    }
}
