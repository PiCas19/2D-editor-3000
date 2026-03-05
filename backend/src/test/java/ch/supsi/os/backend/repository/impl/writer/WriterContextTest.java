package ch.supsi.os.backend.repository.impl.writer;

import ch.supsi.os.backend.config.writer.WriterContextTestModule;
import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WriterContextTest {

    @Inject
    private WriterContext context;

    @Inject
    private IWriterFactory factoryMock;

    private Image image;
    private Path tempDir;
    private WriterStrategy validStrategy;

    @BeforeEach
    void setUp() throws Exception {
        Injector injector = Guice.createInjector(new WriterContextTestModule());
        injector.injectMembers(this);
        image = new Image(1,1);
        image.setPixel(0,0,new Pixel(10,10,10));
        tempDir = Files.createTempDirectory("writertest_");

        validStrategy = factoryMock.create("valid");
    }

    @AfterEach
    void tearDown() throws Exception {
        Files.walk(tempDir)
                .map(Path::toFile)
                .forEach(java.io.File::delete);
    }

    @Test
    void testNoStrategySetExecute() {
        ServiceException ex = assertThrows(ServiceException.class, ()->context.executeStrategy(image, tempDir.resolve("file.ppm").toString()));
        assertTrue(ex.getMessage().contains("No strategy set"));
    }

    @Test
    void testSetStrategyValid() throws Exception {
        context.setStrategy("valid");
        Path file = tempDir.resolve("file.ppm");
        context.executeStrategy(image, file.toString());
    }

    @Test
    void testSetStrategyError() throws Exception {
        context.setStrategy("error");
        ServiceException ex = assertThrows(ServiceException.class, ()->context.executeStrategy(image, tempDir.resolve("file.ppm").toString()));
        assertTrue(ex.getMessage().contains("No strategy set"));
    }

    @Test
    void testExecuteStrategySuccess() throws Exception {
        context.setStrategy("valid");
        Path file = tempDir.resolve("ok.ppm");
        context.executeStrategy(image, file.toString());
    }
}
