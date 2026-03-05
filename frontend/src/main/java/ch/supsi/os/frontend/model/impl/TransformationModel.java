package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.TransformationController;
import ch.supsi.os.frontend.model.api.ITransformationModel;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.TransformationObserver;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link ITransformationModel} interface, managing the list of available transformations.
 *
 * <p>This class interacts with the backend {@link TransformationController} to fetch transformation data
 * and notifies registered {@link TransformationObserver}s of updates. It uses an {@link IDeserializer}
 * to parse transformation data from the backend into {@link Transformation} objects.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TransformationModel implements ITransformationModel {

    private final TransformationController backendController;
    private final IDeserializer deserializer;

    private List<Transformation> currentTransformationList;
    private final List<TransformationObserver> observers;

    /**
     * Constructs a {@code TransformationModel} with the specified deserializer and backend controller.
     *
     * <p>The constructor immediately loads the list of transformations from the backend.</p>
     *
     * @param deserializer the deserializer used to parse transformation data.
     * @param backendController the controller responsible for managing transformations in the backend.
     */
    @Inject
    public TransformationModel(IDeserializer deserializer, TransformationController backendController) {
        this.deserializer = deserializer;
        this.backendController = backendController;
        observers = new ArrayList<>();
        loadTransformationList();
    }

    /**
     * Adds a {@link TransformationObserver} to the list of observers.
     *
     * @param observer the observer to be added.
     */
    @Override
    public void addObserver(TransformationObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Loads the list of available transformations from the backend.
     *
     * <p>The transformation data is fetched as a JSON string from the backend controller, deserialized into
     * a list of {@link Transformation} objects, and stored locally. Observers are notified of the update.</p>
     */
    @Override
    public void loadTransformationList() {
        String transformations = backendController.getAvailableTransformations();
        try {
            currentTransformationList = deserializer.toTransformationList(transformations);
            notifyObservers();
        } catch (JsonProcessingException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Notifies all registered observers of updates to the list of transformations.
     *
     * <p>Each observer's {@link TransformationObserver#onTransformationsUpdate(List)} method is called
     * with the current list of transformations.</p>
     */
    private void notifyObservers() {
        for (TransformationObserver observer : observers) {
            observer.onTransformationsUpdate(currentTransformationList);
        }
    }
}
