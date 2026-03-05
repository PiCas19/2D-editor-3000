package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.config.FileSystemImageRepositoryTestModule;
import ch.supsi.os.backend.repository.api.IImageRepository;
import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.repository.impl.reader.ChainHandler;
import ch.supsi.os.backend.repository.impl.writer.WriterContext;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FileSystemImageRepositoryTest {

    @Inject
    private IImageRepository imageRepository;

    @Inject
    private ChainHandler mockChainHandler;

    @Inject
    private WriterContext mockWriterContext;

    @Inject
    private IWriterFactory mockWriterFactory;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new FileSystemImageRepositoryTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testLoadImageSuccess() throws RepositoryException {
        String mockPath = "test.pbm";
        Image mockImage = new Image(10, 10);
        when(mockChainHandler.read(mockPath)).thenReturn(mockImage);

        Image loadedImage = imageRepository.load(mockPath);

        assertNotNull(loadedImage);
        assertEquals(10, loadedImage.getWidth());
        assertEquals(10, loadedImage.getHeight());
        verify(mockChainHandler).read(mockPath);
    }

    @Test
    void testLoadImageFailure() throws RepositoryException {
        String mockPath = "invalid.pbm";
        when(mockChainHandler.read(mockPath)).thenThrow(new RepositoryException("File not found"));

        RepositoryException exception = assertThrows(RepositoryException.class, () -> imageRepository.load(mockPath));

        assertEquals("File not found", exception.getMessage());
        verify(mockChainHandler).read(mockPath);
    }

    @Test
    void testSaveImageSuccess() throws ServiceException {
        Image mockImage = new Image(10, 10);
        String mockFormat = "pbm";
        String mockPath = "test.pbm";

        doNothing().when(mockWriterContext).setStrategy(mockFormat);
        doNothing().when(mockWriterContext).executeStrategy(mockImage, mockPath);

        assertDoesNotThrow(() -> imageRepository.save(mockImage, mockFormat, mockPath));

        verify(mockWriterContext).setStrategy(mockFormat);
        verify(mockWriterContext).executeStrategy(mockImage, mockPath);
    }

    @Test
    void testGetAvailableWriters() {
        Writer mockWriter = new Writer();
        mockWriter.setKey("pbm");
        mockWriter.setDescription("PBM Writer");
        mockWriter.setClassPath("ch.supsi.os.backend.repository.impl.writer.PBMWriter");

        when(mockWriterFactory.getAvailableWriters()).thenReturn(Collections.singletonList(mockWriter));

        List<Writer> writers = imageRepository.getAvailableWriters();

        assertNotNull(writers);
        assertEquals(1, writers.size());
        assertEquals("pbm", writers.get(0).getKey());
        assertEquals("PBM Writer", writers.get(0).getDescription());
        verify(mockWriterFactory).getAvailableWriters();
    }
}
