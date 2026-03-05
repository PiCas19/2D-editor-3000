package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IPersistenceModel;
import ch.supsi.os.frontend.model.impl.domain.RequestResponse;
import ch.supsi.os.frontend.view.api.IDeserializer;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

class PersistenceControllerTest {

    @Mock
    private IPersistenceModel model;

    @Mock
    private IDeserializer deserializer;

    @Mock
    private IInfoBarView infoBar;

    @Mock
    private TranslationController translator;

    @InjectMocks
    private PersistenceController controller;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSave_Success_ShouldUpdateInfoBar() throws JsonProcessingException {
        String jsonResponse = "{\"success\":true,\"args\":\"Save completed successfully.\"}";
        RequestResponse requestResponse = new RequestResponse(true, "Save completed successfully.");

        when(model.save()).thenReturn(jsonResponse);
        when(deserializer.toRequestResponse(jsonResponse)).thenReturn(requestResponse);

        controller.save();

        verify(model, times(1)).save();
        verify(deserializer, times(1)).toRequestResponse(jsonResponse);
        verify(infoBar, times(1)).update("Save completed successfully.");
        verifyNoMoreInteractions(model, deserializer, infoBar, translator);
    }

    @Test
    void testSave_DeserializationFails_ShouldNotUpdateInfoBar() throws JsonProcessingException {
        String invalidJson = "Invalid JSON";
        when(model.save()).thenReturn(invalidJson);
        when(deserializer.toRequestResponse(invalidJson)).thenThrow(new JsonProcessingException("Deserialization error") {});

        controller.save();

        verify(model, times(1)).save();
        verify(deserializer, times(1)).toRequestResponse(invalidJson);
        verify(infoBar, never()).update(anyString());
        verifyNoMoreInteractions(model, deserializer, infoBar, translator);
    }

    @Test
    void testSaveAs_Success_ShouldUpdateInfoBar() throws JsonProcessingException {
        String jsonResponse = "{\"success\":true,\"args\":\"Save As completed successfully.\"}";
        RequestResponse requestResponse = new RequestResponse(true, "Save As completed successfully.");

        when(model.saveAs()).thenReturn(jsonResponse);
        when(deserializer.toRequestResponse(jsonResponse)).thenReturn(requestResponse);

        controller.saveAs();

        verify(model, times(1)).saveAs();
        verify(deserializer, times(1)).toRequestResponse(jsonResponse);
        verify(infoBar, times(1)).update("Save As completed successfully.");
        verifyNoMoreInteractions(model, deserializer, infoBar, translator);
    }
}
