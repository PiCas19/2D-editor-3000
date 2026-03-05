package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.impl.domain.Writer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WriterTest {

    @Test
    void testConstructorAndGetters() {
        Writer writer = new Writer("pgm", "Portable Graymap (PGM)");

        assertEquals("pgm", writer.getKey());
        assertEquals("Portable Graymap (PGM)", writer.getDescription());
    }
}
