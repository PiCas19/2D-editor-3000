package ch.supsi.os.frontend;

import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.LabeledMatchers;
import org.testfx.matcher.control.TextInputControlMatchers;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.testfx.api.FxAssert.verifyThat;

public class MainViewGUITest extends AbstractMainGUITest {

    private MenuBar menuBar;
    private ListView<String> historyList;
    private ListView<String> pipelineList;
    private TextField searchField;
    private Label statusLabel;
    private Button clearHistoryButton;
    private Button executePipelineButton;
    private ImageView imageView;

    @Override
    public void start(final Stage stage) throws Exception {
        super.start(stage);

        menuBar = lookup("#mainMenuBar").queryAs(MenuBar.class);
        historyList = lookup("#historyList").queryAs(ListView.class);
        pipelineList = lookup("#pipelineList").queryAs(ListView.class);
        searchField = lookup("#searchField").queryAs(TextField.class);
        statusLabel = lookup("#statusLabel").queryAs(Label.class);
        clearHistoryButton = lookup("#clearHistoryButton").queryAs(Button.class);
        executePipelineButton = lookup("#executeButton").queryAs(Button.class);
        imageView = lookup("#imageView").queryAs(ImageView.class);

        sleep(SLEEP_INTERVAL);
    }


    @Test
    void testPipelineListInteractions() {
        step("Add items to the pipeline list", () -> {
            interact(() -> pipelineList.getItems().addAll("Resize", "Rotate"));

            assertTrue(pipelineList.getItems().contains("Resize"), "Pipeline list should contain 'Resize'.");
            assertTrue(pipelineList.getItems().contains("Rotate"), "Pipeline list should contain 'Rotate'.");
        });

        step("Clear the pipeline list", () -> {
            clickOn("#clearButton");
            assertTrue(pipelineList.getItems().isEmpty(), "Pipeline list should be empty.");
        });
    }

    @Test
    void testHistoryViewInteractions() {
        step("Add items to the history list", () -> {
            interact(() -> historyList.getItems().addAll("Operation 1", "Operation 2"));

            assertTrue(historyList.getItems().contains("Operation 1"), "History list should contain 'Operation 1'.");
            assertTrue(historyList.getItems().contains("Operation 2"), "History list should contain 'Operation 2'.");
        });

        step("Clear the history list", () -> {
            clickOn("#clearHistoryButton");
            assertTrue(historyList.getItems().isEmpty(), "History list should be empty.");
        });
    }

    @Test
    void testSearchField() {
        step("Search in the transformations view", () -> {
            clickOn("#searchField");
            write("resize");
            verifyThat(searchField, TextInputControlMatchers.hasText("resize"));
        });
    }

    @Test
    void testStatusLabelUpdate() {
        step("Update the status label in the info bar", () -> {
            interact(() -> statusLabel.setText("Pipeline executed successfully."));
            verifyThat(statusLabel, LabeledMatchers.hasText("Pipeline executed successfully."));
        });
    }


}