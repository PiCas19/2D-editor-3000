package ch.supsi.os.frontend.model.observer;

import ch.supsi.os.frontend.model.impl.domain.Image;

/**
 * Interface for observing changes to an {@link Image}.
 *
 * <p>Implementers of this interface are notified whenever an {@link Image} object is updated.
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ImageObserver {

    /**
     * Called when the observed {@link Image} is updated.
     *
     * @param image the updated {@link Image} object.
     */
    void update(Image image);
}
