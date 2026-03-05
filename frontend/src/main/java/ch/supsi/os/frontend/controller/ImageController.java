package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IImageModel;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.model.impl.domain.RequestResponse;
import ch.supsi.os.frontend.view.api.IDeserializer;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import ch.supsi.os.frontend.view.api.IToolbarView;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

/**
 * Manages image-related functionalities, such as loading images and updating associated views and models.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class ImageController {

    private final IImageModel model;
    private final IDeserializer deserializer;
    private final IInfoBarView infoBarView;
    private final IToolbarView toolbarView;
    private final ITranslationModel translationModel;

    /**
     * Constructs an {@code ImageController} with dependencies injected via Guice.
     *
     * @param model            the image model for loading and managing image data
     * @param deserializer     the deserializer for parsing JSON responses
     * @param infoBarView      the view responsible for displaying information messages
     * @param toolbarView      the view responsible for enabling and disabling toolbar buttons
     * @param translationModel the model responsible for translating messages
     */
    @Inject
    public ImageController(IImageModel model, IDeserializer deserializer, IInfoBarView infoBarView, IToolbarView toolbarView, ITranslationModel translationModel) {
        this.model = model;
        this.deserializer = deserializer;
        this.infoBarView = infoBarView;
        this.toolbarView = toolbarView;
        this.translationModel = translationModel;
    }

    /**
     * Opens a file chooser dialog to allow the user to select an image file,
     * and loads the selected image into the application.
     */
    public void openImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open an Image");

        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            openImage(file.getAbsolutePath());
        }
    }

    /**
     * Loads an image from the specified file path.
     * Deserializes the response and updates the views and model state accordingly.
     *
     * @param filePath the path of the image file to load
     */
    public void openImage(String filePath) {
        if (filePath != null) {
            String responseJson = model.loadImage(filePath);
            RequestResponse response;
            try {
                response = deserializer.toRequestResponse(responseJson);
            } catch (JsonProcessingException e) {
                response = new RequestResponse(false, translationModel.translate("ErrorDeserializing"));
            }
            if (response.isSuccess()) {
                model.notifyObservers();
                toolbarView.enableSaveButtons();
            }
            infoBarView.update(response.getArgs());
        }
    }
}
