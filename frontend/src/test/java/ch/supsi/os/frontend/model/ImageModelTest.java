package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.ImageController;
import ch.supsi.os.frontend.model.impl.ImageModel;
import ch.supsi.os.frontend.model.impl.domain.Image;
import ch.supsi.os.frontend.model.observer.ImageObserver;
import ch.supsi.os.frontend.view.impl.DeserializerJSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mockito;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ImageModelTest {
    private ImageController mockBackendController;
    private DeserializerJSON mockDeserializer;
    private ImageModel imageModel;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        mockBackendController = Mockito.mock(ImageController.class);
        mockDeserializer = Mockito.mock(DeserializerJSON.class);

        imageModel = new ImageModel(mockBackendController, mockDeserializer);
    }

    @Test
    void testAddObserver() {
        ImageObserver mockObserver1 = Mockito.mock(ImageObserver.class);
        ImageObserver mockObserver2 = Mockito.mock(ImageObserver.class);

        imageModel.addObserver(mockObserver1);
        imageModel.addObserver(mockObserver1);  // Test duplicate prevention
        imageModel.addObserver(mockObserver2);
    }

    @Test
    void testNotifyObservers() throws JsonProcessingException {
        String mockImageData = "mockImageData";
        Image mockImage = Mockito.mock(Image.class);

        when(mockBackendController.getCurrentImageData()).thenReturn(mockImageData);
        when(mockDeserializer.toImage(mockImageData)).thenReturn(mockImage);

        ImageObserver mockObserver1 = Mockito.mock(ImageObserver.class);
        ImageObserver mockObserver2 = Mockito.mock(ImageObserver.class);

        imageModel.addObserver(mockObserver1);
        imageModel.addObserver(mockObserver2);

        imageModel.notifyObservers();

        verify(mockBackendController).getCurrentImageData();
        verify(mockDeserializer).toImage(mockImageData);
        verify(mockObserver1).update(mockImage);
        verify(mockObserver2).update(mockImage);
    }

    @Test
    void testNotifyObserversWithJsonProcessingException() throws JsonProcessingException {
        String mockImageData = "mockImageData";

        when(mockBackendController.getCurrentImageData()).thenReturn(mockImageData);
        when(mockDeserializer.toImage(mockImageData))
                .thenThrow(new JsonProcessingException("Test exception") {});

        ImageObserver mockObserver = Mockito.mock(ImageObserver.class);
        imageModel.addObserver(mockObserver);

        imageModel.notifyObservers();

        verify(mockBackendController).getCurrentImageData();
        verify(mockDeserializer).toImage(mockImageData);
        verify(mockObserver).update(null);
    }




    @Test
    void testLoadImage() throws IOException {
        Path imagePath = tempDir.resolve("test-image.pgm");
        Files.createFile(imagePath);

        String testPath = imagePath.toString();
        String expectedResponse = "success";

        when(mockBackendController.loadImage(testPath)).thenReturn(expectedResponse);

        String actualResponse = imageModel.loadImage(testPath);

        verify(mockBackendController).loadImage(testPath);
        assertEquals(expectedResponse, actualResponse);
    }
}