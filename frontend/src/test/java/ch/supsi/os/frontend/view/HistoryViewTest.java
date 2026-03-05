package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.IPipelineModel;
import ch.supsi.os.frontend.model.impl.domain.Event;
import ch.supsi.os.frontend.view.impl.HistoryView;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class HistoryViewTest {

    private HistoryView historyView;
    private IPipelineModel pipelineModelMock;
    private TranslationController translationControllerMock;
    private IEventDispatcher eventDispatcherMock;

    @BeforeAll
    static void setupJavaFX() {
        new JFXPanel();
    }

    @BeforeEach
    void setup() throws Exception {
        pipelineModelMock = mock(IPipelineModel.class);
        translationControllerMock = mock(TranslationController.class);
        eventDispatcherMock = mock(IEventDispatcher.class);

        historyView = new HistoryView(pipelineModelMock, translationControllerMock, eventDispatcherMock);

        setPrivateField("historyList", new ListView<>(), historyView);
        setPrivateField("clearHistoryButton", new Button(), historyView);

        historyView.initialize();
    }

    @Test
    void testInitializeSetsObservers() {
        verify(pipelineModelMock).addObserver(historyView);
    }

    @Test
    void testClearHistory() throws Exception {
        ObservableList<String> operations = FXCollections.observableArrayList("Operation1", "Operation2");
        Platform.runLater(() -> {
            historyView.addOperationsToHistory(operations);
            historyView.clear();
        });
        waitForFX();

        ListView<String> historyList = getPrivateField("historyList", historyView);
        assertTrue(historyList.getItems().isEmpty());
    }


    @Test
    void testOnPipelineUpdateIgnoresEmptyInput() throws Exception {
        IEvent event = new Event("pipeline_executed", "");
        Platform.runLater(() -> historyView.onPipelineUpdate(event));
        waitForFX();

        ListView<String> historyList = getPrivateField("historyList", historyView);
        assertTrue(historyList.getItems().isEmpty());
    }

    private void waitForFX() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @SuppressWarnings("unchecked")
    private <T> T getPrivateField(String fieldName, Object instance) throws Exception {
        Field field = HistoryView.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (T) field.get(instance);
    }

    private void setPrivateField(String fieldName, Object value, Object instance) throws Exception {
        Field field = HistoryView.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(instance, value);
    }
}
