package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.config.repository.ReaderRepositoryJSONTestModule;
import ch.supsi.os.backend.repository.api.IReaderRepository;
import ch.supsi.os.backend.repository.impl.reader.ImageReader;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReaderRepositoryJSONTest {

    @Inject
    private IReaderRepository readerRepository;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new ReaderRepositoryJSONTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testLoadReadersSuccess() {
        List<ImageReader> readers = readerRepository.loadReaders();

        assertNotNull(readers, "The list of readers should not be null");
        assertFalse(readers.isEmpty(), "The list of readers should not be empty");

        assertEquals(2, readers.size(), "The number of loaded readers should match the configuration");

        for (ImageReader reader : readers) {
            assertNotNull(reader, "Each reader instance should not be null");
        }
    }

    @Test
    void testLoadReadersWithInvalidClass() {
        List<ImageReader> readers = readerRepository.loadReaders();

        assertNotNull(readers, "The list of readers should not be null");
        assertTrue(readers.size() > 0, "The list of valid readers should not be empty");
    }

}
