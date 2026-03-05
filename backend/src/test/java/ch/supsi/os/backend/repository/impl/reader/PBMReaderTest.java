package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class PBMReaderTest {
    private ImageReader reader;
    private File file;

    @BeforeEach
    void setUp() {
        reader = new PBMReader();
        file = mock(File.class);
    }

    @Test
    void testValidatePBMFile() throws Exception {
        File tempFile = createTempFile("P1\n3 2\n1 0 1\n0 1 0\n");

        assertTrue(reader.validate(tempFile));
    }

    @Test
    void testInvalidMagicNumber() throws Exception {
        File tempFile = createTempFile("P2\n3 2\n1 0 1\n0 1 0\n");

        assertFalse(reader.validate(tempFile));
    }

    @Test
    void testInvalidDimensions() throws Exception {
        File tempFile = createTempFile("P1\nabc def\n1 0 1\n0 1 0\n");

        assertFalse(reader.validate(tempFile));
    }

    @Test
    void testNegativeDimensions() throws Exception {
        File tempFile = createTempFile("P1\n-3 2\n1 0 1\n0 1 0\n");

        assertFalse(reader.validate(tempFile));
    }

    @Test
    void testReadPBMFile() throws Exception {
        File tempFile = createTempFile("P1\n3 2\n1 0 1\n0 1 0\n");

        Image image = reader.read(tempFile);

        assertNotNull(image);
        assertEquals(3, image.getWidth());
        assertEquals(2, image.getHeight());
        assertEquals(Pixel.blackPixel(), image.getPixel(0, 0));
        assertEquals(Pixel.whitePixel(), image.getPixel(1, 0));
    }

    @Test
    void testReadUnexpectedEndOfFile() throws Exception {
        File tempFile = createTempFile("P1\n3 2\n1 0 1\n");

        RepositoryException exception = assertThrows(RepositoryException.class,
                () -> reader.read(tempFile));
        assertTrue(exception.getMessage().contains("Unexpected end of file"));
    }

    @Test
    void testGetExtension() {
        assertEquals("pbm", reader.getExtension());
    }

    private File createTempFile(String content) throws IOException {
        File tempFile = File.createTempFile("test", ".pbm");
        tempFile.deleteOnExit();
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write(content);
        }
        return tempFile;
    }
}