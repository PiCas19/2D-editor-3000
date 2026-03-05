package ch.supsi.os.backend.config.repository.writer;

import ch.supsi.os.backend.repository.impl.writer.PGMWriter;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import com.google.inject.AbstractModule;

public class PGMWriterTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(WriterStrategy.class).to(PGMWriter.class);
    }
}
