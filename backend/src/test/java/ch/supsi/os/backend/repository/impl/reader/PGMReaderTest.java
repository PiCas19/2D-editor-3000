package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PGMReaderTest {
    private ImageReader reader;

    @BeforeEach
    void setUp() {
        reader = new PGMReader();
    }

    @Test
    void testValidPGMFile() throws IOException {
        String content = """
            P2
            2 2
            255
            0 128
            255 64
            """;
        File file = createTempFile(content);

        assertTrue(reader.validate(file));
    }

    @Test
    void testValidPGMFileWithComments() throws IOException {
        String content = """
            P2
            # This is a comment
            # Another comment
            2 2
            255
            0 128
            255 64
            """;
        File file = createTempFile(content);

        assertTrue(reader.validate(file));
    }

    @Test
    void testInvalidMagicNumber() throws IOException {
        String content = """
            P3
            2 2
            255
            0 128
            255 64
            """;
        File file = createTempFile(content);

        assertFalse(reader.validate(file));
    }

    @Test
    void testInvalidDimensions() throws IOException {
        String content = """
            P2
            -1 2
            255
            0 128
            255 64
            """;
        File file = createTempFile(content);

        assertFalse(reader.validate(file));
    }

    @Test
    void testInvalidMaxValue() throws IOException {
        String content = """
            P2
            2 2
            256
            0 128
            255 64
            """;
        File file = createTempFile(content);

        assertFalse(reader.validate(file));
    }

    @Test
    void testInvalidNumberFormat() throws IOException {
        String content = """
            P2
            abc def
            255
            0 128
            255 64
            """;
        File file = createTempFile(content);

        assertFalse(reader.validate(file));
    }

    @Test
    void testReadValidPGMFile() throws IOException, RepositoryException {
        String content = """
            P2
            2 2
            255
            0 255
            128 64
            """;
        File file = createTempFile(content);

        Image image = reader.read(file);

        assertNotNull(image);
        assertEquals(2, image.getWidth());
        assertEquals(2, image.getHeight());
        assertEquals(0, image.getPixel(0, 0).getRed());
        assertEquals(255, image.getPixel(1, 0).getRed());
        assertEquals(128, image.getPixel(0, 1).getRed());
        assertEquals(64, image.getPixel(1, 1).getRed());
    }

    @Test
    void testReadInvalidFormat() throws IOException, RepositoryException {
        String content = """
            P3
            2 2
            255
            0 255
            128 64
            """;
        File file = createTempFile(content);

        Image image = reader.read(file);
        assertNull(image);
    }

    @Test
    void testReadUnexpectedEndOfFile() throws IOException, RepositoryException {
        String content = """
            P2
            2 2
            255
            0 255
            """;
        File file = createTempFile(content);

        Image image = reader.read(file);
        assertNull(image);
    }

    @Test
    void testReadNotEnoughValues() throws IOException, RepositoryException {
        String content = """
            P2
            2 2
            255
            0 255
            128
            """;
        File file = createTempFile(content);

        Image image = reader.read(file);
        assertNull(image);
    }

    @Test
    void testGetExtension() {
        assertEquals("pgm", reader.getExtension());
    }

    private File createTempFile(String content) throws IOException {
        File tempFile = File.createTempFile("test", ".pgm");
        tempFile.deleteOnExit();
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write(content);
        }
        return tempFile;
    }
}