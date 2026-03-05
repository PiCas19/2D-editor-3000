package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PPMReaderTest {

    private PPMReader ppmReader;
    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        ppmReader = new PPMReader();
    }

    @Test
    void testGetExtension() {
        assertEquals("ppm", ppmReader.getExtension());
    }

    @Test
    void testValidateValidPPMFile() throws IOException {
        File validFile = createValidPPMFile();
        assertTrue(ppmReader.validate(validFile));
    }

    @Test
    void testValidateInvalidMagicNumber() throws IOException {
        File invalidFile = createInvalidPPMFile("P6\n2 2\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n");
        assertFalse(ppmReader.validate(invalidFile));
    }

    @Test
    void testValidateInvalidDimensions() throws IOException {
        File invalidFile = createInvalidPPMFile("P3\n-2 2\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n");
        assertFalse(ppmReader.validate(invalidFile));
    }

    @Test
    void testValidateInvalidMaxRGBValue() throws IOException {
        File invalidFile = createInvalidPPMFile("P3\n2 2\n256\n255 0 0 0 255 0\n0 0 255 255 255 255\n");
        assertFalse(ppmReader.validate(invalidFile));
    }

    @Test
    void testValidateInvalidNumberFormat() throws IOException {
        File invalidFile = createInvalidPPMFile("P3\n2 abc\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n");
        assertFalse(ppmReader.validate(invalidFile));
    }

    @Test
    void testValidateInvalidDimensionsFormat() throws IOException {
        File invalidFile = createInvalidPPMFile("P3\n2\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n");
        assertFalse(ppmReader.validate(invalidFile));
    }

    @Test
    void testValidateNonexistentFile() {
        File nonexistentFile = new File(tempDir.toFile(), "nonexistent.ppm");
        assertFalse(ppmReader.validate(nonexistentFile));
    }

    @Test
    void testReadValidPPMFile() throws IOException {
        File validFile = createValidPPMFile();
        Image image = ppmReader.read(validFile);

        assertNotNull(image);
        assertEquals(2, image.getWidth());
        assertEquals(2, image.getHeight());

        Pixel pixel00 = image.getPixel(0, 0);
        assertEquals(255, pixel00.getRed());
        assertEquals(0, pixel00.getGreen());
        assertEquals(0, pixel00.getBlue());
    }

    @Test
    void testReadInvalidFormat() throws IOException {
        File invalidFile = createInvalidPPMFile("P6\n2 2\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n");
        assertNull(ppmReader.read(invalidFile));
    }

    @Test
    void testReadWithComments() throws IOException {
        String content = "P3\n# This is a comment\n# Another comment\n2 2\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n";
        File fileWithComments = createInvalidPPMFile(content);
        Image image = ppmReader.read(fileWithComments);

        assertNotNull(image);
        assertEquals(2, image.getWidth());
        assertEquals(2, image.getHeight());
    }

    @Test
    void testReadWithInvalidColorValues() throws IOException {
        String content = "P3\n2 2\n255\n300 0 0 0 255 0\n0 0 255 255 255 255\n";
        File fileWithInvalidColors = createInvalidPPMFile(content);
        Image image = ppmReader.read(fileWithInvalidColors);

        assertNotNull(image);
        Pixel pixel00 = image.getPixel(0, 0);
        assertEquals(255, pixel00.getRed());
    }

    @Test
    void testReadWithUnexpectedEndOfFile() throws IOException {
        String content = "P3\n2 2\n255\n255 0 0 0 255\n";
        File truncatedFile = createInvalidPPMFile(content);
        assertNull(ppmReader.read(truncatedFile));
    }

    @Test
    void testReadWithMultipleValuesPerLine() throws IOException {
        String content = "P3\n2 2\n255\n255 0 0 0 255 0 0 0 255 255 255 255\n";
        File multiValueFile = createInvalidPPMFile(content);
        Image image = ppmReader.read(multiValueFile);

        assertNotNull(image);
        assertEquals(2, image.getWidth());
        assertEquals(2, image.getHeight());
    }

    private File createValidPPMFile() throws IOException {
        String content = "P3\n2 2\n255\n255 0 0 0 255 0\n0 0 255 255 255 255\n";
        return createInvalidPPMFile(content);
    }

    private File createInvalidPPMFile(String content) throws IOException {
        File file = new File(tempDir.toFile(), "test.ppm");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content);
        }
        return file;
    }

    private File createTestFile(String fileName, String content) throws IOException {
        File file = new File(tempDir.toFile(), fileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content);
        }
        return file;
    }
}