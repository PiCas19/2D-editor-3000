package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.ITransformationModel;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.view.impl.ToolbarView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ToolbarViewTest {

    private ToolbarView toolbarView;
    private IEventDispatcher mockEventDispatcher;
    private ITransformationModel mockTransformationModel;

    private Menu editMenu;
    private MenuItem openButton;
    private MenuItem saveButton;
    private MenuItem saveAsButton;
    private MenuItem exitButton;
    private MenuItem englishButton;
    private MenuItem italianButton;
    private MenuItem germanButton;
    private MenuItem frenchButton;
    private MenuItem aboutButton;

    @BeforeAll
    static void initJFX() {
        new JFXPanel();
    }

    @BeforeEach
    void setUp() throws Exception {
        mockEventDispatcher = mock(IEventDispatcher.class);
        mockTransformationModel = mock(ITransformationModel.class);

        toolbarView = new ToolbarView(mockEventDispatcher, null, mockTransformationModel);

        editMenu = new Menu();
        openButton = new MenuItem();
        saveButton = new MenuItem();
        saveAsButton = new MenuItem();
        exitButton = new MenuItem();
        englishButton = new MenuItem();
        italianButton = new MenuItem();
        germanButton = new MenuItem();
        frenchButton = new MenuItem();
        aboutButton = new MenuItem();

        initializeField("editMenu", editMenu);
        initializeField("openButton", openButton);
        initializeField("saveButton", saveButton);
        initializeField("saveAsButton", saveAsButton);
        initializeField("exitButton", exitButton);
        initializeField("englishButton", englishButton);
        initializeField("italianButton", italianButton);
        initializeField("germanButton", germanButton);
        initializeField("frenchButton", frenchButton);
        initializeField("aboutButton", aboutButton);

        Platform.runLater(toolbarView::initialize);
    }

    private void initializeField(String fieldName, Object value) throws Exception {
        Field field = ToolbarView.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(toolbarView, value);
    }

    @Test
    void testEnableSaveButtons() {
        Platform.runLater(() -> {
            toolbarView.enableSaveButtons();

            assertFalse(saveButton.isDisable(), "Save button should be enabled.");
            assertFalse(saveAsButton.isDisable(), "Save As button should be enabled.");
            assertEquals("-fx-text-fill: white;", saveButton.getStyle(), "Save button style should be white.");
            assertEquals("-fx-text-fill: white;", saveAsButton.getStyle(), "Save As button style should be white.");
        });

        waitForFX();
    }

    @Test
    void testDisableSaveButtons() {
        Platform.runLater(() -> {
            toolbarView.disableSaveButtons();

            assertTrue(saveButton.isDisable(), "Save button should be disabled.");
            assertTrue(saveAsButton.isDisable(), "Save As button should be disabled.");
            assertEquals("-fx-text-fill: #E0E0E0;", saveButton.getStyle(), "Save button style should be grey.");
            assertEquals("-fx-text-fill: #E0E0E0;", saveAsButton.getStyle(), "Save As button style should be grey.");
        });

        waitForFX();
    }

    @Test
    void testOpenButtonAction() {
        Platform.runLater(() -> {
            openButton.setUserData("openImage");
            openButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("openImage")));
        });

        waitForFX();
    }

    @Test
    void testSaveButtonAction() {
        Platform.runLater(() -> {
            saveButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("save")));
        });

        waitForFX();
    }

    @Test
    void testSaveAsButtonAction() {
        Platform.runLater(() -> {
            saveAsButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("saveAs")));
        });

        waitForFX();
    }

    @Test
    void testExitButtonAction() {
        Platform.runLater(() -> {
            exitButton.setUserData("exit");
            exitButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("exit")));
        });

        waitForFX();
    }

    @Test
    void testLanguageButtonsAction() {
        Platform.runLater(() -> {
            englishButton.setUserData("en-US");
            italianButton.setUserData("it-CH");
            germanButton.setUserData("de-CH");
            frenchButton.setUserData("fr-CH");

            englishButton.fire();
            italianButton.fire();
            germanButton.fire();
            frenchButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("en-US")));
            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("it-CH")));
            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("de-CH")));
            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("fr-CH")));
        });

        waitForFX();
    }

    @Test
    void testAboutButtonAction() {
        Platform.runLater(() -> {
            aboutButton.setUserData("openAbout");
            aboutButton.fire();

            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("openAbout")));
        });

        waitForFX();
    }


    @Test
    void testSetTransformationList() {
        Platform.runLater(() -> {
            Transformation transformation1 = new Transformation("resize", "Resize Transformation");
            Transformation transformation2 = new Transformation("rotate", "Rotate Transformation");
            List<Transformation> transformations = Arrays.asList(transformation1, transformation2);

            toolbarView.setTransformationList(transformations);

            assertEquals(2, editMenu.getItems().size(), "Edit menu should contain two items.");
            MenuItem menuItem1 = editMenu.getItems().get(0);
            MenuItem menuItem2 = editMenu.getItems().get(1);

            assertEquals("Resize Transformation", menuItem1.getText(), "First menu item text should match.");
            assertEquals("Rotate Transformation", menuItem2.getText(), "Second menu item text should match.");

            menuItem1.fire();
            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("resize")));

            menuItem2.fire();
            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("rotate")));
        });

        waitForFX();
    }

    @Test
    void testOnTransformationsUpdate() {
        Platform.runLater(() -> {
            Transformation transformation1 = new Transformation("resize", "Resize Transformation");
            Transformation transformation2 = new Transformation("rotate", "Rotate Transformation");
            List<Transformation> transformations = Arrays.asList(transformation1, transformation2);

            toolbarView.onTransformationsUpdate(transformations);

            assertEquals(2, editMenu.getItems().size(), "Edit menu should contain two items.");
            assertEquals("Resize Transformation", editMenu.getItems().get(0).getText(), "First menu item text should match.");
            assertEquals("Rotate Transformation", editMenu.getItems().get(1).getText(), "Second menu item text should match.");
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
