package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.PersistenceController;
import ch.supsi.os.frontend.model.api.IPersistenceModel;
import ch.supsi.os.frontend.model.impl.domain.Writer;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link IPersistenceModel} interface, managing file saving operations.
 *
 * <p>This class interacts with the backend {@link PersistenceController} for saving files
 * and uses an {@link IDeserializer} to parse available writer formats. It also provides
 * a user interface for saving files with specific formats using {@link FileChooser}.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class PersistenceModel implements IPersistenceModel {

    private final PersistenceController backendController;
    private final IDeserializer deserializer;
    private final List<Writer> availableWriters;

    /**
     * Constructs a {@code PersistenceModel} with the specified backend controller and deserializer.
     *
     * <p>The constructor initializes the list of available writers by fetching and deserializing
     * data from the backend controller. If deserialization fails, the list of writers is empty.</p>
     *
     * @param backendController the backend controller responsible for persistence operations.
     * @param deserializer the deserializer used to parse writer format data.
     */
    @Inject
    public PersistenceModel(PersistenceController backendController, IDeserializer deserializer) {
        this.backendController = backendController;
        this.deserializer = deserializer;
        List<Writer> temp;
        try {
            temp = deserializer.toWriterList(backendController.getAvailableWriters());
        } catch (JsonProcessingException e) {
            System.out.println(e.getMessage());
            temp = new ArrayList<>();
        }
        availableWriters = temp;
    }

    /**
     * Saves the current data using the default format and location.
     *
     * @return a string response from the backend indicating the result of the save operation.
     */
    @Override
    public String save() {
        return backendController.save();
    }

    /**
     * Prompts the user to select a file format and location to save the current data.
     *
     * <p>The method opens a {@link FileChooser} dialog for the user to specify the desired file
     * format and location. It appends the correct file extension if missing and delegates
     * the save operation to the backend controller.</p>
     *
     * @return a string response from the backend indicating the result of the save operation.
     */
    @Override
    public String saveAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save as");

        for (Writer writer : availableWriters) {
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(writer.getDescription(), "*." + writer.getKey())
            );
        }

        File file = fileChooser.showSaveDialog(new Stage());
        String format = "";
        String path = "";
        if (file != null) {
            format = getSelectedFormat(fileChooser);
            path = ensureFileExtension(file, format).getAbsolutePath();
        }
        return backendController.save(format, path);
    }

    /**
     * Determines the format selected by the user in the {@link FileChooser}.
     *
     * @param fileChooser the {@link FileChooser} instance used for file selection.
     * @return the key of the selected format.
     * @throws IllegalArgumentException if the selected format is unknown.
     */
    private String getSelectedFormat(FileChooser fileChooser) {
        String description = fileChooser.getSelectedExtensionFilter().getDescription();
        for (Writer writer : availableWriters) {
            if (writer.getDescription().equals(description)) {
                return writer.getKey();
            }
        }
        throw new IllegalArgumentException("Unknown format selected");
    }

    /**
     * Ensures the file has the correct extension for the selected format.
     *
     * <p>If the file name does not already end with the expected extension, this method appends
     * the correct extension to the file name.</p>
     *
     * @param file the file selected by the user.
     * @param format the selected file format.
     * @return a {@link File} object with the correct extension.
     */
    private File ensureFileExtension(File file, String format) {
        if (!file.getName().endsWith("." + format)) {
            return new File(file.getAbsolutePath() + "." + format);
        }
        return file;
    }
}
