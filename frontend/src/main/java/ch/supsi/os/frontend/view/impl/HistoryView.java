package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.IPipelineModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.model.observer.PipelineObserver;
import ch.supsi.os.frontend.view.api.IHistoryView;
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

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The {@code HistoryView} class implements the {@link IHistoryView} and {@link PipelineObserver} interfaces
 * to manage and display a history of operations performed in the pipeline.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Display a list of past operations executed in the pipeline.</li>
 *   <li>Clear the history on user request.</li>
 *   <li>Update the history dynamically based on pipeline events.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single
 * instance is used throughout the application.</p>
 *
 * @see IHistoryView
 * @see PipelineObserver
 * @see ListView
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class HistoryView implements IHistoryView, PipelineObserver {

    @FXML
    private ListView<String> historyList;

    @FXML
    private Button clearHistoryButton;

    private final ObservableList<String> historyItems = FXCollections.observableArrayList();

    private final IPipelineModel pipelineModel;

    private final TranslationController translationController;

    private final IEventDispatcher eventDispatcher;

    /**
     * Constructs a {@code HistoryView} instance with the required dependencies.
     *
     * @param pipelineModel         the {@link IPipelineModel} to observe for pipeline updates
     * @param translationController the {@link TranslationController} for translating operation names
     * @param eventDispatcher       the {@link IEventDispatcher} for dispatching user events
     */
    @Inject
    public HistoryView(IPipelineModel pipelineModel, TranslationController translationController, IEventDispatcher eventDispatcher) {
        this.pipelineModel = pipelineModel;
        this.translationController = translationController;
        this.eventDispatcher = eventDispatcher;
    }

    /**
     * Initializes the {@code HistoryView} by setting up the history list and behaviors.
     */
    @FXML
    public void initialize() {
        historyList.setItems(historyItems);
        historyList.setCellFactory(lv -> new IndexedListCell());
        pipelineModel.addObserver(this);
        initializeBehaviours();
    }

    /**
     * Sets up the behaviors for the history view components, including the clear history button.
     */
    public void initializeBehaviours() {
        clearHistoryButton.setOnAction(event -> eventDispatcher.dispatchEvent(new Event("clearHistory")));
    }

    /**
     * Adds a list of operations to the history view.
     *
     * @param operations an {@link ObservableList} of operations to be added
     */
    @Override
    public void addOperationsToHistory(ObservableList<String> operations) {
        historyItems.addAll(0, operations);
    }

    /**
     * Clears all operations from the history view.
     */
    @Override
    public void clear() {
        historyItems.clear();
    }

    /**
     * Updates the history view based on events from the pipeline model.
     *
     * @param event the {@link IEvent} containing pipeline update information
     */
    @Override
    public void onPipelineUpdate(IEvent event) {
        if (event.getName().equals("pipeline_executed")) {
            String input = event.getArgs();
            if (!input.isEmpty()) {
                List<String> transformationList = Arrays.stream(input.trim().split("\\s+"))
                        .map(translationController::translate)
                        .collect(Collectors.toList());

                Collections.reverse(transformationList);
                historyItems.addAll(0, transformationList);
            }
        }
    }

    /**
     * Custom list cell class to display history items with an indexed label.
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
                Label contentLabel = new Label(item);
                hbox.getChildren().addAll(indexLabel, contentLabel);
                setGraphic(hbox);
            }
        }
    }
}
