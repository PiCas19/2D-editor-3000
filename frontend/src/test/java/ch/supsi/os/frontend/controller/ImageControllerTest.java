package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IImageModel;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.model.impl.domain.RequestResponse;
import ch.supsi.os.frontend.view.api.IDeserializer;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import ch.supsi.os.frontend.view.api.IToolbarView;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ImageControllerTest {

    private IImageModel mockModel;
    private IDeserializer mockDeserializer;
    private IInfoBarView mockInfoBarView;
    private IToolbarView mockToolbarView;
    private ITranslationModel mockTranslationModel;
    private ImageController imageController;

    @BeforeEach
    void setUp() {
        mockModel = mock(IImageModel.class);
        mockDeserializer = mock(IDeserializer.class);
        mockInfoBarView = mock(IInfoBarView.class);
        mockToolbarView = mock(IToolbarView.class);
        mockTranslationModel = mock(ITranslationModel.class);

        imageController = new ImageController(mockModel, mockDeserializer, mockInfoBarView, mockToolbarView, mockTranslationModel);
    }

    @Test
    void testOpenImageSuccess() throws JsonProcessingException {
        String imagePath = "path/to/image";
        String responseJson = "{\"success\":true,\"args\":\"Image loaded successfully\"}";
        RequestResponse response = new RequestResponse(true, "Image loaded successfully");

        when(mockModel.loadImage(imagePath)).thenReturn(responseJson);
        when(mockDeserializer.toRequestResponse(responseJson)).thenReturn(response);

        imageController.openImage(imagePath);

        verify(mockModel).loadImage(imagePath);
        verify(mockDeserializer).toRequestResponse(responseJson);
        verify(mockToolbarView).enableSaveButtons();
        verify(mockInfoBarView).update("Image loaded successfully");
    }

    @Test
    void testOpenImageErrorDeserialization() throws JsonProcessingException {
        String imagePath = "path/to/image";
        String responseJson = "invalid JSON";
        when(mockModel.loadImage(imagePath)).thenReturn(responseJson);
        when(mockDeserializer.toRequestResponse(responseJson)).thenThrow(new JsonProcessingException("Error parsing JSON") {});
        when(mockTranslationModel.translate("ErrorDeserializing")).thenReturn("Error deserializing response from server");

        imageController.openImage(imagePath);

        verify(mockModel).loadImage(imagePath);
        verify(mockDeserializer).toRequestResponse(responseJson);
        verify(mockInfoBarView).update("Error deserializing response from server");
        verify(mockToolbarView, never()).enableSaveButtons();
    }

    @Test
    void testOpenImageNoFilePathProvided() throws JsonProcessingException {
        verify(mockModel, never()).loadImage(anyString());
        verify(mockDeserializer, never()).toRequestResponse(anyString());
        verify(mockInfoBarView, never()).update(anyString());
        verify(mockToolbarView, never()).enableSaveButtons();
    }
}
