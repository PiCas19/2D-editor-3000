package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.repository.impl.writer.PBMWriter;
import ch.supsi.os.backend.repository.impl.writer.PGMWriter;
import ch.supsi.os.backend.repository.impl.writer.PPMWriter;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import com.google.inject.AbstractModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WriterFactoryJSONTest {

    private IWriterFactory writerFactory;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new AbstractModule() {
            @Override
            protected void configure() {
                bind(IWriterFactory.class).to(WriterFactoryJSON.class);
            }
        });
        writerFactory = injector.getInstance(IWriterFactory.class);
    }

    @Test
    void testCreate() throws RepositoryException {
        WriterStrategy ppmWriter = writerFactory.create("ppm");
        assertNotNull(ppmWriter);
        assertTrue(ppmWriter instanceof PPMWriter);

        WriterStrategy pgmWriter = writerFactory.create("pgm");
        assertNotNull(pgmWriter);
        assertTrue(pgmWriter instanceof PGMWriter);

        WriterStrategy pbmWriter = writerFactory.create("pbm");
        assertNotNull(pbmWriter);
        assertTrue(pbmWriter instanceof PBMWriter);
    }

    @Test
    void testCreateInvalidFormat() {
        assertThrows(RepositoryException.class, () ->
                writerFactory.create("invalid")
        );
    }

    @Test
    void testGetAvailableWriters() {
        var writers = writerFactory.getAvailableWriters();
        assertNotNull(writers);
        assertFalse(writers.isEmpty());
        assertEquals(3, writers.size());

        assertTrue(writers.stream().anyMatch(w -> w.getKey().equals("ppm")));
        assertTrue(writers.stream().anyMatch(w -> w.getKey().equals("pgm")));
        assertTrue(writers.stream().anyMatch(w -> w.getKey().equals("pbm")));
    }
}