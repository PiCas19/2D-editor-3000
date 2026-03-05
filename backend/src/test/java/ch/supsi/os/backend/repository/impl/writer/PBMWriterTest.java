package ch.supsi.os.backend.repository.impl.writer;

import ch.supsi.os.backend.config.repository.writer.PBMWriterTestModule;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PBMWriterTest {

    @Inject
    private WriterStrategy writer;

    private Path tempDir;
    private Image image;

    @BeforeEach
    void setUp() throws Exception {
        Injector injector = Guice.createInjector(new PBMWriterTestModule());
        injector.injectMembers(this);
        tempDir = Files.createTempDirectory("test_pbm_");
        image = new Image(2,2);
        image.setPixel(0,0,new Pixel(0,0,0));
        image.setPixel(1,1,new Pixel(255,255,255));
    }

    @AfterEach
    void tearDown() throws Exception {
        Files.walk(tempDir)
                .map(Path::toFile)
                .forEach(File::delete);
    }

    @Test
    void testExecuteValid() throws Exception {
        Path file = tempDir.resolve("valid.pbm");
        writer.execute(image, file.toString());
        assertTrue(Files.exists(file));
        String content = Files.readString(file);
        assertTrue(content.contains("P1"));
    }

    @Test
    void testInvalidCharactersInPath() {
        Path file = tempDir.resolve("invalid*name.pbm");
        RepositoryException ex = assertThrows(RepositoryException.class, ()->writer.execute(image, file.toString()));
        assertTrue(ex.getMessage().contains("invalid characters"));
    }

    @Test
    void testPathIsDirectory() {
        RepositoryException ex = assertThrows(RepositoryException.class, ()->writer.execute(image, tempDir.toString()));
        assertTrue(ex.getMessage().contains("is a directory"));
    }

    @Test
    void testNonExistentParent() {
        Path file = tempDir.resolve("nonexistent").resolve("file.pbm");
        RepositoryException ex = assertThrows(RepositoryException.class, ()->writer.execute(image, file.toString()));
        assertTrue(ex.getMessage().contains("non-existent or not writable"));
    }

    @Test
    void testIOException() throws Exception {
        Path file = tempDir.resolve("ioerror.pbm");
        Files.createDirectory(file);
        RepositoryException ex = assertThrows(RepositoryException.class, ()->writer.execute(image, file.toString()));
        assertTrue(ex.getMessage().contains("directory"));
    }
}
