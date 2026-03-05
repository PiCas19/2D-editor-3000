package ch.supsi.os.frontend.model.observer;

import ch.supsi.os.frontend.model.impl.domain.Transformation;

import java.util.List;

/**
 * Interface for observing updates to the list of available transformations.
 *
 * <p>Implementers of this interface are notified whenever the list of {@link Transformation}
 * objects is updated, providing a mechanism to synchronize views and other components.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface TransformationObserver {

    /**
     * Called when the list of transformations is updated.
     *
     * @param transformationList the updated list of {@link Transformation} objects.
     */
    void onTransformationsUpdate(List<Transformation> transformationList);
}
