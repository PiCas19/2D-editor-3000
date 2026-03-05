package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.config.service.ImageServiceTestModule;
import ch.supsi.os.backend.repository.api.IImageRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ImageServiceTest {
    @Inject
    private IImageRepository mockImageRepository;

    private ImageService imageService;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new ImageServiceTestModule());
        injector.injectMembers(this);
        imageService = injector.getInstance(ImageService.class);
    }

    @Test
    void testLoad() throws ServiceException, RepositoryException {
        String path = "test/image.jpg";
        Image mockImage = new Image(100, 100);
        when(mockImageRepository.load(path)).thenReturn(mockImage);

        imageService.load(path);

        verify(mockImageRepository).load(path);
        assertEquals(mockImage, imageService.get());
    }

    @Test
    void testLoadThrowsServiceException() throws RepositoryException {
        String path = "invalid/path.jpg";
        when(mockImageRepository.load(path))
                .thenThrow(new RepositoryException("File not found"));

        ServiceException exception = assertThrows(ServiceException.class,
                () -> imageService.load(path));
        assertTrue(exception.getMessage().contains("Error loading image from path"));
    }

    @Test
    void testSaveWithFormatAndPath() throws ServiceException, RepositoryException {
        Image image = new Image(100, 100);
        imageService.set(image);
        String format = "jpg";
        String path = "test/output.jpg";

        imageService.save(format, path);

        verify(mockImageRepository).save(image, format, path);
    }

    @Test
    void testSaveWithFormatAndPathThrowsServiceException() throws RepositoryException {
        Image image = new Image(100, 100);
        imageService.set(image);
        String format = "jpg";
        String path = "invalid/path.jpg";

        doThrow(new RepositoryException("Error saving file"))
                .when(mockImageRepository).save(any(Image.class), eq(format), eq(path));

        ServiceException exception = assertThrows(ServiceException.class,
                () -> imageService.save(format, path));
        assertTrue(exception.getMessage().contains("Error saving image to path"));
    }

    @Test
    void testSaveWithDefaults() throws ServiceException, RepositoryException {
        Image image = new Image(100, 100);
        image.setDefaultPath("test/default.jpg");
        image.setDefaultExtension("jpg");
        imageService.set(image);

        String result = imageService.save();

        assertEquals("test/default.jpg", result);
        verify(mockImageRepository).save(image, "jpg", "test/default.jpg");
    }

    @Test
    void testSaveWithDefaultsThrowsServiceException() throws RepositoryException {
        Image image = new Image(100, 100);
        image.setDefaultPath("invalid/path.jpg");
        image.setDefaultExtension("jpg");
        imageService.set(image);

        doThrow(new RepositoryException("Error saving file"))
                .when(mockImageRepository).save(any(Image.class), anyString(), anyString());

        assertThrows(ServiceException.class, () -> imageService.save());
    }

    @Test
    void testGet() {
        Image image = new Image(100, 100);
        imageService.set(image);
        assertEquals(image, imageService.get());
    }

    @Test
    void testSet() {
        Image image = new Image(100, 100);
        imageService.set(image);
        assertSame(image, imageService.get());
    }

    @Test
    void testImageExistsTrue() {
        Image image = new Image(100, 100);
        imageService.set(image);
        assertTrue(imageService.imageExists());
    }

    @Test
    void testImageExistsFalse() {
        assertFalse(imageService.imageExists());
    }

    @Test
    void testGetAvailableWriters() {
        List<Writer> writers = new ArrayList<>();
        Writer writer = new Writer();
        writer.setKey("jpg");
        writer.setDescription("JPEG Writer");
        writers.add(writer);

        when(mockImageRepository.getAvailableWriters()).thenReturn(writers);

        List<Writer> result = imageService.getAvailableWriters();

        assertEquals(writers, result);
        verify(mockImageRepository).getAvailableWriters();
    }

}