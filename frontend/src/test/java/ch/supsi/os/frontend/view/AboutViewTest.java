package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.model.impl.domain.Developer;
import ch.supsi.os.frontend.view.impl.AboutView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class AboutViewTest {

    private AboutView aboutView;
    private TranslationController mockTranslationController;

    private Label versionLabel;
    private Label buildDateLabel;
    private VBox developersContainer;
    private Stage aboutStage;

    @BeforeAll
    static void initJFX() {
        new JFXPanel();
    }

    @BeforeEach
    void setUp() throws Exception {
        Platform.runLater(() -> {
            try {
                mockTranslationController = mock(TranslationController.class);
                aboutView = new AboutView(mockTranslationController);

                versionLabel = new Label();
                buildDateLabel = new Label();
                developersContainer = new VBox();
                aboutStage = new Stage();

                initializeField("versionLabel", versionLabel);
                initializeField("buildDateLabel", buildDateLabel);
                initializeField("developersContainer", developersContainer);
                initializeField("aboutStage", aboutStage);
            } catch (Exception e) {
                e.printStackTrace();
                fail("Exception during setup: " + e.getMessage());
            }
        });
        waitForFX();
    }


    private void initializeField(String fieldName, Object value) throws Exception {
        Field field = AboutView.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(aboutView, value);
    }

    @Test
    void testShowAbout() {
        Platform.runLater(() -> {
            AboutInfo aboutInfo = new AboutInfo("1.0.0", "2024-12-15", getSampleDevelopers());

            when(mockTranslationController.translate("Version")).thenReturn("Version");
            when(mockTranslationController.translate("BuildDate")).thenReturn("Build Date");
            when(mockTranslationController.translate("Developer")).thenReturn("Developer");

            aboutView.showAbout(aboutInfo);

            assertEquals("Version 1.0.0", versionLabel.getText(), "Version label should display the correct version.");
            assertEquals("Build Date 2024-12-15", buildDateLabel.getText(), "Build date label should display the correct build date.");
            assertEquals(2, developersContainer.getChildren().size(), "Developers container should have two children.");

            assertTrue(aboutStage.isShowing(), "About stage should be visible.");
        });
        waitForFX();
    }

    @Test
    void testPopulateDevelopersVBox() {
        Platform.runLater(() -> {
            try {
                when(mockTranslationController.translate("Developer")).thenReturn("Developer");

                var method = AboutView.class.getDeclaredMethod("populateDevelopersVBox", List.class);
                method.setAccessible(true);
                method.invoke(aboutView, getSampleDevelopers());

                assertEquals(2, developersContainer.getChildren().size(), "Developers container should have two children.");
                Label firstDeveloper = (Label) developersContainer.getChildren().get(0);
                assertEquals("John Doe - john.doe@example.com (Developer)", firstDeveloper.getText(), "First developer information should be correct.");
            } catch (Exception e) {
                fail("Exception during test: " + e.getMessage());
            }
        });
        waitForFX();
    }


    private List<Developer> getSampleDevelopers() {
        return Arrays.asList(
                new Developer("John Doe", "john.doe@example.com", "Developer"),
                new Developer("Jane Smith", "jane.smith@example.com", "Developer")
        );
    }

    private void waitForFX() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
