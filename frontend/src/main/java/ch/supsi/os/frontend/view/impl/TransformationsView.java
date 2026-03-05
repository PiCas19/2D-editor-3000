package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.ITransformationModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.model.observer.TransformationObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * The {@code TransformationsView} class is responsible for displaying and filtering
 * transformations in the application's UI. It allows users to search and filter
 * transformations by type (e.g., geometric transformations or color filters) and
 * dispatch events to apply selected transformations.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Display a list of transformations dynamically.</li>
 *   <li>Filter transformations based on user input or selected type.</li>
 *   <li>Dispatch events to trigger transformations.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single instance
 * is used throughout the application. It also implements the {@link TransformationObserver}
 * interface to observe updates to the list of available transformations.</p>
 *
 * @see TransformationObserver
 * @see Transformation
 * @see IEventDispatcher
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class TransformationsView implements TransformationObserver {

    @FXML
    private TextField searchField;
    @FXML
    private VBox transformationsContainer;
    @FXML
    private ToggleButton showAllBtn;
    @FXML
    private ToggleButton showTransformationsBtn;
    @FXML
    private ToggleButton showColorFiltersBtn;

    private static TransformationsView instance;
    private final TranslationController translationController;
    private final IEventDispatcher eventDispatcher;
    private final ITransformationModel transformationModel;
    private List<Transformation> currentTransformations;

    /**
     * Constructs a {@code TransformationsView} instance with the required dependencies.
     *
     * @param translationController the {@link TranslationController} for translating transformation labels
     * @param eventDispatcher       the {@link IEventDispatcher} for dispatching events
     * @param transformationModel   the {@link ITransformationModel} for observing transformations
     */
    @Inject
    public TransformationsView(TranslationController translationController, IEventDispatcher eventDispatcher, ITransformationModel transformationModel) {
        this.translationController = translationController;
        this.eventDispatcher = eventDispatcher;
        this.transformationModel = transformationModel;
    }

    /**
     * Initializes the view, setting up listeners and registering as an observer to the transformation model.
     */
    @FXML
    public void initialize() {
        transformationModel.addObserver(this);
        updateToggleButtonStates(showAllBtn);
        searchField.textProperty().addListener((observable, oldValue, newValue) -> filterAndDisplayTransformations());
    }

    /**
     * Updates the transformations list when the model is updated.
     *
     * @param transformationList the new list of transformations
     */
    @Override
    public void onTransformationsUpdate(List<Transformation> transformationList) {
        this.currentTransformations = transformationList;
        filterAndDisplayTransformations();
    }

    /**
     * Handles the action to show all transformations, updating the toggle button states and filtering the list.
     */
    @FXML
    public void handleShowAllTransformations() {
        updateToggleButtonStates(showAllBtn);
        filterAndDisplayTransformations();
    }

    /**
     * Handles the action to show only geometric transformations, updating the toggle button states and filtering the list.
     */
    @FXML
    public void handleShowGeometricTransformations() {
        updateToggleButtonStates(showTransformationsBtn);
        filterAndDisplayTransformations();
    }

    /**
     * Handles the action to show only color filters, updating the toggle button states and filtering the list.
     */
    @FXML
    public void handleShowColorFilters() {
        updateToggleButtonStates(showColorFiltersBtn);
        filterAndDisplayTransformations();
    }

    /**
     * Updates the states of the toggle buttons to reflect the selected filter.
     *
     * @param selectedButton the toggle button to be marked as selected
     */
    public void updateToggleButtonStates(ToggleButton selectedButton) {
        showAllBtn.setSelected(selectedButton == showAllBtn);
        showTransformationsBtn.setSelected(selectedButton == showTransformationsBtn);
        showColorFiltersBtn.setSelected(selectedButton == showColorFiltersBtn);
    }

    /**
     * Filters and displays the list of transformations based on the current filter and search query.
     */
    public void filterAndDisplayTransformations() {
        if (currentTransformations == null) return;

        List<Transformation> filteredList = currentTransformations.stream()
                .filter(this::matchesCurrentFilter)
                .filter(this::matchesSearchQuery)
                .collect(Collectors.toList());

        populateTransformationsList(filteredList);
    }

    /**
     * Determines if a transformation matches the currently selected filter.
     *
     * @param transformation the transformation to check
     * @return {@code true} if the transformation matches the filter, {@code false} otherwise
     */
    public boolean matchesCurrentFilter(Transformation transformation) {
        if (showAllBtn.isSelected()) {
            return true;
        } else if (showTransformationsBtn.isSelected()) {
            return transformation.getType().equalsIgnoreCase("GEOMETRIC");
        } else if (showColorFiltersBtn.isSelected()) {
            return transformation.getType().equalsIgnoreCase("COLOR_FILTER");
        }
        return true;
    }

    /**
     * Determines if a transformation matches the current search query.
     *
     * @param transformation the transformation to check
     * @return {@code true} if the transformation matches the search query, {@code false} otherwise
     */
    public boolean matchesSearchQuery(Transformation transformation) {
        String searchText = searchField.getText().toLowerCase().trim();
        if (searchText.isEmpty()) {
            return true;
        }

        String translatedText = translationController.translate(transformation.getTranslationKey())
                .replaceAll("\"", "")
                .toLowerCase();

        return translatedText.contains(searchText);
    }

    /**
     * Populates the container with the filtered list of transformations.
     *
     * @param transformationList the list of transformations to display
     */
    public void populateTransformationsList(List<Transformation> transformationList) {
        transformationsContainer.getChildren().clear();

        if (transformationList.isEmpty()) {
            Label placeholder = new Label("No transformations found");
            placeholder.getStyleClass().add("placeholder");
            transformationsContainer.getChildren().add(placeholder);
        } else {
            for (Transformation transformation : transformationList) {
                HBox card = createTransformationCard(transformation.getTranslationKey());
                transformationsContainer.getChildren().add(card);
            }
        }
    }

    /**
     * Creates a UI card for a specific transformation.
     *
     * @param transformationKey the key of the transformation to display
     * @return an {@link HBox} representing the transformation
     */
    public HBox createTransformationCard(String transformationKey) {
        HBox card = new HBox();
        card.getStyleClass().add("transformation-card");
        card.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        Label transformationLabel = new Label(translationController.translate(transformationKey).replaceAll("\"", ""));
        transformationLabel.getStyleClass().add("transformation-label");
        transformationLabel.setWrapText(true);
        transformationLabel.setMaxWidth(300);
        HBox.setHgrow(transformationLabel, javafx.scene.layout.Priority.ALWAYS);

        Region spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.NEVER);

        Button addButton = new Button("+");
        addButton.getStyleClass().add("add-button");
        addButton.setOnAction(event -> eventDispatcher.dispatchEvent(new Event(transformationKey)));
        card.getChildren().addAll(transformationLabel, spacer, addButton);
        return card;
    }
}
