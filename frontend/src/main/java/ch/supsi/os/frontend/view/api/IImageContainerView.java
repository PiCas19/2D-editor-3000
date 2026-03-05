package ch.supsi.os.frontend.view.api;

import ch.supsi.os.frontend.model.impl.domain.Image;

/**
 * The {@code IImageContainerView} interface defines the methods required for managing
 * the display and update of images in the view layer.
 * It allows updating the currently displayed image in the container.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Update the view with a new image.</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public interface IImageContainerView {

    /**
     * Updates the image displayed in the container view.
     *
     * @param imageDTO the {@link Image} object representing the new image to be displayed
     */
    void update(Image imageDTO);
}
