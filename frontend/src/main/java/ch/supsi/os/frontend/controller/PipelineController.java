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
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Manages the pipeline of transformations to be applied to an image.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class PipelineController {

    private final IPipelineModel pipelineModel;
    private final IImageModel imageModel;
    private final IDeserializer deserializer;
    private final IInfoBarView infoBarView;
    private final IHistoryView historyView;
    private final ITranslationModel translationModel;

    /**
     * Constructs a {@code PipelineController} with dependencies injected via Guice.
     *
     * @param pipelineModel   the model responsible for managing the pipeline of transformations
     * @param imageModel      the model representing the current image
     * @param deserializer    the deserializer to parse responses and transformations
     * @param infoBarView     the view responsible for displaying messages in the info bar
     * @param historyView     the view displaying the history of operations
     * @param translationModel the model responsible for translating messages
     */
    @Inject
    public PipelineController(IPipelineModel pipelineModel, IImageModel imageModel, IDeserializer deserializer, IInfoBarView infoBarView, IHistoryView historyView, ITranslationModel translationModel) {
        this.pipelineModel = pipelineModel;
        this.imageModel = imageModel;
        this.deserializer = deserializer;
        this.translationModel = translationModel;
        this.historyView = historyView;
        this.infoBarView = infoBarView;
    }

    /**
     * Adds a transformation to the pipeline.
     *
     * @param operation the name of the transformation to add
     */
    public void addTransformation(String operation) {
        try {
            pipelineModel.addTransformation(operation);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Clears all transformations from the pipeline.
     * Updates the info bar to indicate that the pipeline has been cleared.
     */
    public void clearPipeline() {
        pipelineModel.clearPipeline();
        infoBarView.update(translationModel.translate("PipelineCleared"));
    }

    /**
     * Executes the pipeline of transformations on the current image.
     * Updates the info bar with the success or failure message.
     * Notifies observers if the execution is successful.
     */
    public void executePipeline() {
        String response = pipelineModel.executePipeline();
        List<Transformation> transformationsApplied;
        try {
            RequestResponse requestResponse = deserializer.toRequestResponse(response);
            if (requestResponse.isSuccess()) {
                String transformations = requestResponse.getArgs();
                infoBarView.update(translationModel.translate("PipelineExecuted"));
                transformationsApplied = deserializer.toTransformationList(transformations);
                imageModel.notifyObservers();
                pipelineModel.notifyPipelineExecution(transformationsApplied);
            } else {
                String errorMessage = String.format(translationModel.translate("PipelineFailed"), requestResponse.getArgs());
                infoBarView.update(errorMessage);
            }
        } catch (JsonProcessingException ex) {
            String errorMessage = String.format(translationModel.translate("PipelineFailed"), ex.getMessage());
            infoBarView.update(errorMessage);
        }
    }
}
