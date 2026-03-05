package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.IPipelineModel;
import ch.supsi.os.frontend.view.impl.PipelineView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PipelineViewTest {

    private PipelineView pipelineView;
    private ListView<String> pipelineList;
    private Button executeButton;
    private Button clearButton;
    private IEventDispatcher mockEventDispatcher;
    private IPipelineModel mockPipelineModel;

    @BeforeAll
    static void initJFX() {
        new JFXPanel();
    }

    @BeforeEach
    void setUp() throws Exception {
        mockEventDispatcher = mock(IEventDispatcher.class);
        mockPipelineModel = mock(IPipelineModel.class);
        pipelineView = new PipelineView(null, mockEventDispatcher, mockPipelineModel);

        pipelineList = new ListView<>();
        executeButton = new Button();
        clearButton = new Button();

        Field pipelineListField = PipelineView.class.getDeclaredField("pipelineList");
        pipelineListField.setAccessible(true);
        pipelineListField.set(pipelineView, pipelineList);

        Field executeButtonField = PipelineView.class.getDeclaredField("executeButton");
        executeButtonField.setAccessible(true);
        executeButtonField.set(pipelineView, executeButton);

        Field clearButtonField = PipelineView.class.getDeclaredField("clearButton");
        clearButtonField.setAccessible(true);
        clearButtonField.set(pipelineView, clearButton);

        Platform.runLater(pipelineView::initialize);
    }

    @Test
    void testConstructor() {
        assertNotNull(pipelineView, "PipelineView instance should not be null.");
    }

    @Test
    void testInitialize() {
        assertNotNull(pipelineList, "Pipeline list should be initialized.");
        assertNotNull(executeButton, "Execute button should be initialized.");
        assertNotNull(clearButton, "Clear button should be initialized.");
        assertTrue(pipelineList.getItems().isEmpty(), "Pipeline list should be empty on initialization.");
    }

    @Test
    void testAddTransformation() {
        Platform.runLater(() -> {
            pipelineView.onPipelineUpdate(new ch.supsi.os.frontend.model.impl.domain.Event("transformation_added", "Resize"));

            assertEquals(1, pipelineList.getItems().size(), "Pipeline list should contain one item.");
            assertEquals("Resize", pipelineList.getItems().get(0), "Pipeline list should contain 'Resize'.");
        });

        waitForFX();
    }

    @Test
    void testClearPipeline() {
        Platform.runLater(() -> {
            pipelineList.getItems().addAll("Resize", "Rotate");

            pipelineView.onPipelineUpdate(new ch.supsi.os.frontend.model.impl.domain.Event("pipeline_cleared", ""));

            assertTrue(pipelineList.getItems().isEmpty(), "Pipeline list should be empty after clearing.");
        });

        waitForFX();
    }

    @Test
    void testExecutePipelineButton() {
        Platform.runLater(() -> {
            executeButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("executePipeline")));
        });

        waitForFX();
    }

    @Test
    void testClearPipelineButton() {
        Platform.runLater(() -> {
            clearButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("clearPipeline")));
        });

        waitForFX();
    }

    @Test
    void testPipelineExecuted() {
        Platform.runLater(() -> {
            pipelineList.getItems().addAll("Resize", "Rotate");

            pipelineView.onPipelineUpdate(new ch.supsi.os.frontend.model.impl.domain.Event("pipeline_executed", ""));

            assertTrue(pipelineList.getItems().isEmpty(), "Pipeline list should be empty after execution.");
        });

        waitForFX();
    }

    private void waitForFX() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
