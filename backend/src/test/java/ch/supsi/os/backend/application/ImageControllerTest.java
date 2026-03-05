package ch.supsi.os.backend.application;

import ch.supsi.os.backend.config.application.ImageControllerTestModule;
import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ImageControllerTest {
    @Inject
    private IImageService mockImageService;

    @Inject
    private ISerializerService mockSerializerService;

    @Inject
    private ITranslationService mockTranslationService;

    private ImageController imageController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new ImageControllerTestModule());
        injector.injectMembers(this);
        imageController = injector.getInstance(ImageController.class);
    }

    @Test
    void testLoadImageSuccess() throws ServiceException {
        String path = "test/image.jpg";
        String translatedMessage = "Image loaded successfully";
        RequestResponse successResponse = RequestResponse.success(translatedMessage, path);
        String expectedSerializedResponse = "{\"status\":\"success\",\"message\":\"Image loaded successfully\"}";

        when(mockTranslationService.translate("ImageLoaded")).thenReturn(translatedMessage);
        when(mockSerializerService.serialize(any(RequestResponse.class))).thenReturn(expectedSerializedResponse);

        String result = imageController.loadImage(path);

        assertNotNull(result);
        assertEquals(expectedSerializedResponse, result);
        verify(mockImageService).load(path);
        verify(mockTranslationService).translate("ImageLoaded");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testLoadImageFailure() throws ServiceException {
        String path = "invalid/path.jpg";
        String errorMessage = "File not found";
        RequestResponse errorResponse = RequestResponse.error(errorMessage);
        String expectedSerializedResponse = "{\"status\":\"error\",\"message\":\"File not found\"}";

        doThrow(new ServiceException(errorMessage)).when(mockImageService).load(path);
        when(mockSerializerService.serialize(any(RequestResponse.class))).thenReturn(expectedSerializedResponse);

        String result = imageController.loadImage(path);

        assertNotNull(result);
        assertEquals(expectedSerializedResponse, result);
        verify(mockImageService).load(path);
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testGetCurrentImageData() {
        Image mockImage = new Image(100, 100);
        String expectedSerializedImage = "{\"image\":\"serialized\"}";

        mockImage.setDefaultPath("/path/to/image");
        mockImage.setDefaultExtension("jpg");

        when(mockImageService.get()).thenReturn(mockImage);
        when(mockSerializerService.serialize(mockImage)).thenReturn(expectedSerializedImage);

        String result = imageController.getCurrentImageData();

        assertNotNull(result);
        assertEquals(expectedSerializedImage, result);
        verify(mockImageService).get();
        verify(mockSerializerService).serialize(mockImage);
    }

    @Test
    void testImageExists() {
        when(mockImageService.imageExists()).thenReturn(true);

        String result = imageController.imageExists();

        assertEquals("true", result);
        verify(mockImageService).imageExists();
    }

    @Test
    void testImageDoesNotExist() {
        when(mockImageService.imageExists()).thenReturn(false);

        String result = imageController.imageExists();

        assertEquals("false", result);
        verify(mockImageService).imageExists();
    }
}