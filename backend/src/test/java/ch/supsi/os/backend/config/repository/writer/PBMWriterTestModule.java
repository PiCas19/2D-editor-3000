package ch.supsi.os.backend.config.repository.writer;

import ch.supsi.os.backend.repository.impl.writer.PBMWriter;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import com.google.inject.AbstractModule;

public class PBMWriterTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(WriterStrategy.class).to(PBMWriter.class);
    }
}
