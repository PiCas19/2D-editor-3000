package ch.supsi.os.frontend.view.api;

import ch.supsi.os.frontend.model.impl.domain.Transformation;

import java.util.List;

/**
 * The {@code IToolbarView} interface defines the methods required for managing
 * and interacting with the toolbar in the application's view layer.
 * It provides functionality to update the toolbar's state and behavior.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Set the list of transformations available in the toolbar.</li>
 *   <li>Enable or disable save-related buttons.</li>
 *   <li>Initialize the behaviors associated with the toolbar's components.</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public interface IToolbarView {

    /**
     * Sets the list of transformations available in the toolbar.
     *
     * @param transformationList a {@link List} of {@link Transformation} objects to display in the toolbar
     */
    void setTransformationList(List<Transformation> transformationList);

    /**
     * Enables the save-related buttons in the toolbar.
     */
    void enableSaveButtons();

    /**
     * Disables the save-related buttons in the toolbar.
     */
    void disableSaveButtons();

    /**
     * Initializes the behaviors associated with the components of the toolbar.
     */
    void initializeBehaviours();
}
