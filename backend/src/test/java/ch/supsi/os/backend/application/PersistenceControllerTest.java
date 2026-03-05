package ch.supsi.os.backend.application;

import ch.supsi.os.backend.config.application.PersistenceControllerTestModule;
import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.domain.wrapper.WriterList;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PersistenceControllerTest {
    @Inject
    private IImageService mockImageService;

    @Inject
    private ISerializerService mockSerializerService;

    @Inject
    private ITranslationService mockTranslationService;

    private PersistenceController persistenceController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new PersistenceControllerTestModule());
        injector.injectMembers(this);
        persistenceController = injector.getInstance(PersistenceController.class);
    }

    @Test
    void testGetAvailableWriters() {
        Writer writer1 = new Writer();
        writer1.setKey("pbm");
        writer1.setDescription("PBM Writer");
        List<Writer> writers = Arrays.asList(writer1);
        String expectedJson = "{\"writers\":[{\"key\":\"pbm\",\"description\":\"PBM Writer\"}]}";

        when(mockImageService.getAvailableWriters()).thenReturn(writers);
        when(mockSerializerService.serialize(any(WriterList.class))).thenReturn(expectedJson);

        String result = persistenceController.getAvailableWriters();
        assertEquals(expectedJson, result);
        verify(mockImageService).getAvailableWriters();
        verify(mockSerializerService).serialize(any(WriterList.class));
    }

    @Test
    void testSaveWithFormatAndPathWhenNoImage() {
        when(mockImageService.imageExists()).thenReturn(false);
        when(mockTranslationService.translate("SaveFailNoImageLoaded")).thenReturn("Cannot save. No image loaded.");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"Cannot save. No image loaded.\"}");

        String result = persistenceController.save("png", "/path/to/image.png");
        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockTranslationService).translate("SaveFailNoImageLoaded");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
        verifyNoMoreInteractions(mockImageService);
    }

    @Test
    void testSaveWithFormatAndPathSuccess() throws ServiceException {
        when(mockImageService.imageExists()).thenReturn(true);
        when(mockTranslationService.translate("ImageSaved")).thenReturn("Image saved successfully.");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":true,\"args\":\"Image saved successfully. /path/to/image.png\"}");

        String result = persistenceController.save("png", "/path/to/image.png");
        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockImageService).save("png", "/path/to/image.png");
        verify(mockTranslationService).translate("ImageSaved");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testSaveWithFormatAndPathServiceException() throws ServiceException {
        when(mockImageService.imageExists()).thenReturn(true);
        doThrow(new ServiceException("Failed to save image"))
                .when(mockImageService).save("png", "/path/to/image.png");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"Failed to save image\"}");

        String result = persistenceController.save("png", "/path/to/image.png");
        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockImageService).save("png", "/path/to/image.png");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testSaveWithoutParametersWhenNoImage() {
        when(mockImageService.imageExists()).thenReturn(false);
        when(mockTranslationService.translate("SaveFailNoImageLoaded")).thenReturn("Cannot save. No image loaded.");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"Cannot save. No image loaded.\"}");

        String result = persistenceController.save();
        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockTranslationService).translate("SaveFailNoImageLoaded");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
        verifyNoMoreInteractions(mockImageService);
    }

    @Test
    void testSaveWithoutParametersSuccess() throws ServiceException {
        when(mockImageService.imageExists()).thenReturn(true);
        when(mockImageService.save()).thenReturn("/default/path/image.png");
        when(mockTranslationService.translate("ImageSaved")).thenReturn("Image saved successfully.");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":true,\"args\":\"Image saved successfully. /default/path/image.png\"}");

        String result = persistenceController.save();
        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockImageService).save();
        verify(mockTranslationService).translate("ImageSaved");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testSaveWithoutParametersServiceException() throws ServiceException {
        when(mockImageService.imageExists()).thenReturn(true);
        when(mockImageService.save()).thenThrow(new ServiceException("Failed to save image"));
        when(mockTranslationService.translate("ImageSaved")).thenReturn("Image saved successfully.");
        when(mockSerializerService.serialize(any(RequestResponse.class)))
                .thenReturn("{\"success\":false,\"args\":\"Image saved successfully.\"}");

        String result = persistenceController.save();
        assertNotNull(result);
        verify(mockImageService).imageExists();
        verify(mockImageService).save();
        verify(mockTranslationService).translate("ImageSaved");
        verify(mockSerializerService).serialize(any(RequestResponse.class));
    }

    @Test
    void testImageExists() {
        when(mockImageService.imageExists()).thenReturn(true);
        assertTrue(persistenceController.imageExists());
        verify(mockImageService).imageExists();

        when(mockImageService.imageExists()).thenReturn(false);
        assertFalse(persistenceController.imageExists());
        verify(mockImageService, times(2)).imageExists();
    }
}