package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.ImageController;
import ch.supsi.os.frontend.model.api.IImageModel;
import ch.supsi.os.frontend.model.impl.domain.Image;
import ch.supsi.os.frontend.model.observer.ImageObserver;
import ch.supsi.os.frontend.view.impl.DeserializerJSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link IImageModel} interface for managing image data and notifying observers.
 *
 * <p>This class interacts with the backend {@link ImageController} to fetch and load image data,
 * and notifies registered {@link ImageObserver} instances when the image changes.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class ImageModel implements IImageModel {

    private final ImageController backendController;
    private final DeserializerJSON deserializer;
    private final List<ImageObserver> observers;

    /**
     * Constructs an {@code ImageModel} with the specified backend controller and JSON deserializer.
     *
     * @param backendController the controller responsible for backend image operations.
     * @param deserializer the JSON deserializer used to parse image data from the backend.
     */
    @Inject
    public ImageModel(ImageController backendController, DeserializerJSON deserializer) {
        this.backendController = backendController;
        this.deserializer = deserializer;
        this.observers = new ArrayList<>();
    }

    /**
     * Adds an {@link ImageObserver} to the list of observers.
     *
     * @param observer the observer to be added.
     */
    @Override
    public void addObserver(ImageObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Notifies all registered observers about an image update.
     *
     * <p>The current image data is fetched from the backend and deserialized into an {@link Image} object.
     * Each observer is then updated with the new image data.</p>
     *
     * <p>If an error occurs during deserialization, the observers are updated with {@code null}.</p>
     */
    @Override
    public void notifyObservers() {
        Image image = null;
        try {
            image = deserializer.toImage(backendController.getCurrentImageData());
        } catch (JsonProcessingException e) {
            System.err.println(e.getMessage());
        }
        for (ImageObserver observer : observers) {
            observer.update(image);
        }
    }

    /**
     * Loads an image from the specified path.
     *
     * <p>This method delegates the loading operation to the backend controller and returns its response.</p>
     *
     * @param path the file path of the image to be loaded.
     * @return a string response from the backend indicating the result of the operation.
     */
    @Override
    public String loadImage(String path) {
        return backendController.loadImage(path);
    }
}
