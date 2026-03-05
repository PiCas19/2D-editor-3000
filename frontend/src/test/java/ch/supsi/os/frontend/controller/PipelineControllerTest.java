package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IImageModel;
import ch.supsi.os.frontend.model.api.IPipelineModel;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.model.impl.domain.RequestResponse;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.view.api.IDeserializer;
import ch.supsi.os.frontend.view.api.IHistoryView;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class PipelineControllerTest {

    @Mock
    private IPipelineModel pipelineModel;

    @Mock
    private IImageModel imageModel;

    @Mock
    private IDeserializer deserializer;

    @Mock
    private IInfoBarView infoBar;

    @Mock
    private IHistoryView historyView;

    @Mock
    private ITranslationModel translator;

    @InjectMocks
    private PipelineController controller;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddTransformation_ShouldCallAddTransformation() {
        String operation = "resize";

        controller.addTransformation(operation);

        verify(pipelineModel, times(1)).addTransformation(operation);
        verifyNoMoreInteractions(pipelineModel, imageModel, deserializer, infoBar, historyView, translator);
    }

    @Test
    void testAddTransformation_ShouldHandleException() {
        String operation = "invalidOperation";
        doThrow(new RuntimeException("Invalid operation")).when(pipelineModel).addTransformation(operation);

        controller.addTransformation(operation);

        verify(pipelineModel, times(1)).addTransformation(operation);
        verifyNoMoreInteractions(pipelineModel, imageModel, deserializer, infoBar, historyView, translator);
    }

    @Test
    void testExecutePipeline_Success_ShouldUpdateInfoBarAndNotify() throws JsonProcessingException {
        String jsonResponse = "{\"success\":true,\"args\":\"[{\\\"type\\\":\\\"resize\\\",\\\"parameters\\\":{\\\"width\\\":100,\\\"height\\\":100}}]\"}";
        RequestResponse requestResponse = new RequestResponse(true, "[{\"type\":\"resize\",\"parameters\":{\"width\":100,\"height\":100}}]");
        List<Transformation> transformations = List.of(new Transformation("resize", Collections.singletonMap("width", 100).toString()));

        when(pipelineModel.executePipeline()).thenReturn(jsonResponse);
        when(deserializer.toRequestResponse(jsonResponse)).thenReturn(requestResponse);
        when(deserializer.toTransformationList(requestResponse.getArgs())).thenReturn(transformations);
        when(translator.translate("PipelineExecuted")).thenReturn("Pipeline executed successfully.");

        controller.executePipeline();

        verify(pipelineModel, times(1)).executePipeline();
        verify(deserializer, times(1)).toRequestResponse(jsonResponse);
        verify(translator, times(1)).translate("PipelineExecuted"); // Verifica interazione con translator
        verify(infoBar, times(1)).update("Pipeline executed successfully.");
        verify(deserializer, times(1)).toTransformationList(requestResponse.getArgs());
        verify(imageModel, times(1)).notifyObservers();
        verify(pipelineModel, times(1)).notifyPipelineExecution(transformations);
        verifyNoMoreInteractions(pipelineModel, imageModel, deserializer, infoBar, historyView, translator);
    }

    @Test
    void testExecutePipeline_Failure_ShouldUpdateInfoBarWithError() throws JsonProcessingException {
        // Arrange
        String jsonResponse = "{\"success\":false,\"args\":\"Error executing pipeline.\"}";
        RequestResponse requestResponse = new RequestResponse(false, "Error executing pipeline.");
        String errorMessage = "Pipeline execution failed: Error executing pipeline.";

        when(pipelineModel.executePipeline()).thenReturn(jsonResponse);
        when(deserializer.toRequestResponse(jsonResponse)).thenReturn(requestResponse);
        when(translator.translate("PipelineFailed")).thenReturn("Pipeline execution failed: %s");

        controller.executePipeline();

        verify(pipelineModel, times(1)).executePipeline();
        verify(deserializer, times(1)).toRequestResponse(jsonResponse);
        verify(translator, times(1)).translate("PipelineFailed");
        verify(infoBar, times(1)).update(errorMessage);
        verifyNoMoreInteractions(pipelineModel, imageModel, deserializer, infoBar, historyView, translator);
    }

    @Test
    void testExecutePipeline_DeserializationFails_ShouldUpdateInfoBarWithError() throws JsonProcessingException {
        String jsonResponse = "Invalid JSON";
        String exceptionMessage = "Deserialization error.";
        String errorMessage = String.format("Pipeline execution failed: %s", exceptionMessage);

        when(pipelineModel.executePipeline()).thenReturn(jsonResponse);
        when(deserializer.toRequestResponse(jsonResponse)).thenThrow(new JsonProcessingException("Deserialization error.") {});
        when(translator.translate("PipelineFailed")).thenReturn("Pipeline execution failed: %s");

        controller.executePipeline();

        verify(pipelineModel, times(1)).executePipeline();
        verify(deserializer, times(1)).toRequestResponse(jsonResponse);
        verify(translator, times(1)).translate("PipelineFailed");
        verify(infoBar, times(1)).update(errorMessage);
        verifyNoMoreInteractions(pipelineModel, imageModel, deserializer, infoBar, historyView, translator);
    }
}
