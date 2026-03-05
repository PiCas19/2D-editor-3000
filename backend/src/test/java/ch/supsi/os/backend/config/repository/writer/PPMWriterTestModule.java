package ch.supsi.os.backend.config.repository.writer;

import ch.supsi.os.backend.repository.impl.writer.PPMWriter;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import com.google.inject.AbstractModule;

public class PPMWriterTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(WriterStrategy.class).to(PPMWriter.class);
    }
}