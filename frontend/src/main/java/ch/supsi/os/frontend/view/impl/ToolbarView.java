package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.ITransformationModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.TransformationObserver;
import ch.supsi.os.frontend.view.api.IToolbarView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;

import java.util.List;

/**
 * The {@code ToolbarView} class implements the {@link IToolbarView} and {@link TransformationObserver} interfaces.
 * It is responsible for managing the toolbar in the application's UI, including its dynamic behavior and updates.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Initialize toolbar menu items and behaviors.</li>
 *   <li>Update the toolbar dynamically based on available transformations.</li>
 *   <li>Handle user actions on toolbar buttons and dispatch corresponding events.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single instance is used throughout the application.</p>
 *
 * @see IToolbarView
 * @see TransformationObserver
 * @see MenuItem
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class ToolbarView implements TransformationObserver, IToolbarView {

    private final IEventDispatcher IEventDispatcher;
    private final TranslationController translationController;
    private final ITransformationModel transformationModel;

    @FXML
    public Menu editMenu;
    @FXML
    public MenuItem openButton;
    @FXML
    public MenuItem saveButton;
    @FXML
    public MenuItem saveAsButton;
    @FXML
    public MenuItem exitButton;
    @FXML
    public MenuItem englishButton;
    @FXML
    public MenuItem italianButton;
    @FXML
    public MenuItem germanButton;
    @FXML
    public MenuItem frenchButton;
    @FXML
    public MenuItem aboutButton;

    /**
     * Constructs a {@code ToolbarView} instance with the required dependencies.
     *
     * @param IEventDispatcher       the {@link IEventDispatcher} for dispatching user actions as events
     * @param translationController  the {@link TranslationController} for translating menu item text
     * @param transformationModel    the {@link ITransformationModel} for observing transformations
     */
    @Inject
    public ToolbarView(IEventDispatcher IEventDispatcher, TranslationController translationController, ITransformationModel transformationModel) {
        this.IEventDispatcher = IEventDispatcher;
        this.translationController = translationController;
        this.transformationModel = transformationModel;
    }

    /**
     * Initializes the toolbar by setting up behaviors and registering as an observer to the transformation model.
     */
    @FXML
    public void initialize() {
        transformationModel.addObserver(this);
        initializeBehaviours();
    }

    /**
     * Enables the save buttons in the toolbar.
     */
    @Override
    public void enableSaveButtons() {
        saveAsButton.setDisable(false);
        saveAsButton.setStyle("-fx-text-fill: white;");
        saveButton.setDisable(false);
        saveButton.setStyle("-fx-text-fill: white;");
    }

    /**
     * Disables the save buttons in the toolbar.
     */
    @Override
    public void disableSaveButtons() {
        saveButton.setDisable(true);
        saveButton.setStyle("-fx-text-fill: #E0E0E0;");
        saveAsButton.setDisable(true);
        saveAsButton.setStyle("-fx-text-fill: #E0E0E0;");
    }

    /**
     * Initializes the behaviors of the toolbar buttons and their associated events.
     */
    @Override
    public void initializeBehaviours() {
        saveAsButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(saveAsButton.getId())));
        saveButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(saveButton.getId())));
        disableSaveButtons();
        openButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(openButton.getUserData().toString())));
        englishButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(englishButton.getUserData().toString())));
        italianButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(italianButton.getUserData().toString())));
        germanButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(germanButton.getUserData().toString())));
        frenchButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(frenchButton.getUserData().toString())));
        aboutButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(aboutButton.getUserData().toString())));
        exitButton.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(exitButton.getUserData().toString())));
    }

    /**
     * Updates the toolbar's transformation menu items when the list of transformations changes.
     *
     * @param transformationList the new list of transformations
     */
    @Override
    public void onTransformationsUpdate(List<Transformation> transformationList) {
        setTransformationList(transformationList);
    }

    /**
     * Sets the list of transformations in the toolbar's menu.
     *
     * @param transformationList the list of transformations to be added to the toolbar menu
     */
    @Override
    public void setTransformationList(List<Transformation> transformationList) {
        for (Transformation transformation : transformationList) {
            String transformationKey = transformation.getTranslationKey();
            MenuItem menuItem = new MenuItem();
            String menuItemText =
                    String.format(
                            translationController.translate("AddTransformation"),
                            translationController.translate(transformationKey));
            menuItem.setId(transformationKey);
            menuItem.setText(menuItemText);
            menuItem.setUserData(transformation);
            menuItem.setOnAction(event -> IEventDispatcher.dispatchEvent(new Event(transformationKey)));
            editMenu.getItems().add(menuItem);
        }
    }
}
