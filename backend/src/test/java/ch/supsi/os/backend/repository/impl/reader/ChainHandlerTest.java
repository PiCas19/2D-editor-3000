package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.config.repository.reader.ChainHandlerTestModule;
import ch.supsi.os.backend.repository.api.IReaderRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ChainHandlerTest {
    private ChainHandler chainHandler;
    private ImageReader mockReader1;
    private ImageReader mockReader2;
    private IReaderRepository mockReaderRepository;
    private Injector injector;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        mockReaderRepository = mock(IReaderRepository.class);
        mockReader1 = mock(ImageReader.class);
        mockReader2 = mock(ImageReader.class);

        injector = Guice.createInjector(new ChainHandlerTestModule(mockReaderRepository));

        chainHandler = injector.getInstance(ChainHandler.class);
    }

    @Test
    void testReadWithValidReader() throws RepositoryException, IOException {
        File testFile = createTestFile("test.ppm");
        Image expectedImage = new Image(100, 100);

        when(mockReaderRepository.loadReaders()).thenReturn(Arrays.asList(mockReader1, mockReader2));
        when(mockReader1.validate(any())).thenReturn(true);
        when(mockReader1.read(any())).thenReturn(expectedImage);
        when(mockReader1.getExtension()).thenReturn("ppm");

        Image result = chainHandler.read(testFile.getAbsolutePath());

        assertNotNull(result);
        assertEquals(testFile.getAbsolutePath(), result.getDefaultPath());
        assertEquals("ppm", result.getDefaultExtension());
        verify(mockReader1).validate(any());
        verify(mockReader1).read(any());
        verify(mockReader2, never()).validate(any());
    }

    @Test
    void testReadWithMultipleReaders() throws RepositoryException, IOException {
        File testFile = createTestFile("test.ppm");
        Image expectedImage = new Image(100, 100);

        when(mockReaderRepository.loadReaders()).thenReturn(Arrays.asList(mockReader1, mockReader2));
        when(mockReader1.validate(any())).thenReturn(false);
        when(mockReader2.validate(any())).thenReturn(true);
        when(mockReader2.read(any())).thenReturn(expectedImage);
        when(mockReader2.getExtension()).thenReturn("ppm");

        Image result = chainHandler.read(testFile.getAbsolutePath());

        assertNotNull(result);
        assertEquals(testFile.getAbsolutePath(), result.getDefaultPath());
        assertEquals("ppm", result.getDefaultExtension());
        verify(mockReader1).validate(any());
        verify(mockReader2).validate(any());
        verify(mockReader2).read(any());
    }

    @Test
    void testReadWithNoCompatibleReaders() throws IOException {
        File testFile = createTestFile("test.unknown");
        when(mockReaderRepository.loadReaders()).thenReturn(Arrays.asList(mockReader1, mockReader2));
        when(mockReader1.validate(any())).thenReturn(false);
        when(mockReader2.validate(any())).thenReturn(false);

        RepositoryException exception = assertThrows(RepositoryException.class,
                () -> chainHandler.read(testFile.getAbsolutePath())
        );

        assertEquals("No compatible readers found", exception.getMessage());
        verify(mockReader1).validate(any());
        verify(mockReader2).validate(any());
    }

    @Test
    void testReadWithEmptyReaderList() throws IOException {
        File testFile = createTestFile("test.ppm");
        when(mockReaderRepository.loadReaders()).thenReturn(Collections.emptyList());

        assertThrows(RepositoryException.class,
                () -> chainHandler.read(testFile.getAbsolutePath())
        );
    }

    @Test
    void testReadWithNonexistentFile() {
        when(mockReaderRepository.loadReaders()).thenReturn(Arrays.asList(mockReader1, mockReader2));

        String nonExistentPath = tempDir.resolve("nonexistent.ppm").toString();
        assertThrows(RepositoryException.class,
                () -> chainHandler.read(nonExistentPath)
        );
    }

    private File createTestFile(String fileName) throws IOException {
        File file = new File(tempDir.toFile(), fileName);
        Files.writeString(file.toPath(), "test content");
        return file;
    }
}