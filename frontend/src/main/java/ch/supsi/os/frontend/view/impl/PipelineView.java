package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.IPipelineModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.model.observer.PipelineObserver;
import ch.supsi.os.frontend.view.api.IPipelineView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;

/**
 * The {@code PipelineView} class implements the {@link IPipelineView} and {@link PipelineObserver} interfaces,
 * providing functionality for displaying and interacting with the pipeline operations in the application's UI.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Display the current pipeline operations as a list.</li>
 *   <li>Provide user controls to execute or clear the pipeline.</li>
 *   <li>Update the view dynamically based on pipeline-related events.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring a single instance is used throughout the application.</p>
 *
 * @see IPipelineView
 * @see PipelineObserver
 * @see ListView
 * @see TranslationController
 * @see IEventDispatcher
 * @see IPipelineModel
 * @see Event
 *
 * @author Luca Del Curto
 * @author
 */
@Singleton
public class PipelineView implements PipelineObserver, IPipelineView {
    @FXML
    private ListView<String> pipelineList;
    private ObservableList<String> items;
    @FXML
    private Button executeButton;
    @FXML
    private Button clearButton;
    private final TranslationController translationController;
    private final IEventDispatcher eventDispatcher;
    private final IPipelineModel pipelineModel;

    /**
     * Constructs a {@code PipelineView} instance with the required dependencies.
     *
     * @param translationController the {@link TranslationController} for translating operation names
     * @param eventDispatcher       the {@link IEventDispatcher} for dispatching user events
     * @param pipelineModel         the {@link IPipelineModel} to observe for pipeline updates
     */
    @Inject
    public PipelineView(TranslationController translationController, IEventDispatcher eventDispatcher, IPipelineModel pipelineModel) {
        this.translationController = translationController;
        this.eventDispatcher = eventDispatcher;
        this.pipelineModel = pipelineModel;
    }

    /**
     * Initializes the {@code PipelineView} by setting up the pipeline list and behaviors.
     */
    @FXML
    public void initialize() {
        items = FXCollections.observableArrayList();
        pipelineList.setItems(items);
        pipelineList.setCellFactory(lv -> new IndexedListCell());
        pipelineModel.addObserver(this);
        initializeBehaviours();
    }

    /**
     * Sets up the behaviors for the pipeline view components, including the execute and clear buttons.
     */
    public void initializeBehaviours() {
        executeButton.setOnAction(event -> eventDispatcher.dispatchEvent(new Event("executePipeline")));
        clearButton.setOnAction(event -> eventDispatcher.dispatchEvent(new Event("clearPipeline")));
    }

    /**
     * Updates the pipeline view based on events from the pipeline model.
     *
     * @param IEvent the {@link IEvent} containing pipeline update information
     */
    @Override
    public void onPipelineUpdate(IEvent IEvent) {
        switch (IEvent.getName().toLowerCase()) {
            case "transformation_added":
                items.add(IEvent.getArgs());
                break;
            case "pipeline_cleared":
                items.clear();
                break;
            case "pipeline_executed":
                items.clear();
                break;
        }
    }

    /**
     * Custom list cell class to display pipeline items with an indexed label.
     */
    private class IndexedListCell extends ListCell<String> {
        @Override
        protected void updateItem(String item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setGraphic(null);
                setText(null);
            } else {
                HBox hbox = new HBox(5);
                Label indexLabel = new Label((getIndex() + 1) + ".");
                indexLabel.getStyleClass().add("index-label");
                Label contentLabel = new Label(translationController.translate(item).replaceAll("\"", ""));
                hbox.getChildren().addAll(indexLabel, contentLabel);
                setGraphic(hbox);
            }
        }
    }
}
