package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IPersistenceModel;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.model.impl.domain.RequestResponse;
import ch.supsi.os.frontend.view.api.IDeserializer;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Handles persistence operations such as saving and saving with a new filename.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class PersistenceController {

    private final IPersistenceModel model;
    private final IInfoBarView infoBarView;
    private final IDeserializer deserializer;
    private final ITranslationModel translationModel;

    /**
     * Constructs a {@code PersistenceController} with dependencies injected via Guice.
     *
     * @param model             the model responsible for managing persistence operations
     * @param deserializer      the deserializer to handle responses from the model
     * @param infoBarView       the view responsible for displaying messages in the info bar
     * @param translationModel  the model responsible for translating messages
     */
    @Inject
    public PersistenceController(IPersistenceModel model, IDeserializer deserializer, IInfoBarView infoBarView, ITranslationModel translationModel) {
        this.model = model;
        this.deserializer = deserializer;
        this.infoBarView = infoBarView;
        this.translationModel = translationModel;
    }

    /**
     * Saves the current state of the application using the default save method.
     * Updates the info bar with the result of the operation.
     */
    public void save() {
        String response = model.save();
        try {
            RequestResponse requestResponse = deserializer.toRequestResponse(response);
            infoBarView.update(requestResponse.getArgs());
        } catch (JsonProcessingException e) {
            infoBarView.update(translationModel.translate("ErrorDeserializing"));
            e.printStackTrace();
        }
    }

    /**
     * Saves the current state of the application with a new filename.
     * Updates the info bar with the result of the operation.
     */
    public void saveAs() {
        String response = model.saveAs();
        try {
            RequestResponse requestResponse = deserializer.toRequestResponse(response);
            infoBarView.update(requestResponse.getArgs());
        } catch (JsonProcessingException e) {
            infoBarView.update(translationModel.translate("ErrorDeserializing"));
            e.printStackTrace();
        }
    }
}
