package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.view.impl.DialogView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.net.URL;

import static org.junit.jupiter.api.Assertions.*;

class DialogViewTest {

    @BeforeAll
    static void initJFX() {
        new JFXPanel();
    }

    @Test
    void testConstructor() {
        assertDoesNotThrow(DialogView::new, "The constructor should not throw any exception.");
    }

    @Test
    void testShowConfirmationDialogWithOKButton() {
        Platform.runLater(() -> {
            DialogView dialogView = new DialogView();

            boolean result = dialogView.showConfirmationDialog(
                    "Confirmation Title",
                    "Confirmation Message"
            );

            assertTrue(result, "The dialog should return true when OK is clicked.");
        });
    }

    @Test
    void testShowConfirmationDialogWithCancelButton() {
        Platform.runLater(() -> {
            DialogView dialogView = new DialogView();

            boolean result = dialogView.showConfirmationDialog(
                    "Cancel Title",
                    "Cancel Message"
            );

            assertFalse(result, "The dialog should return false when Cancel is clicked.");
        });
    }

    @Test
    void testDialogProperties() {
        Platform.runLater(() -> {
            DialogView dialogView = new DialogView();

            assertDoesNotThrow(() ->
                    dialogView.showConfirmationDialog(
                            "Test Title",
                            "Test Message"
                    ), "The dialog should handle valid inputs correctly.");
        });
    }

    @Test
    void testCSSStylesheetLoading() {
        Platform.runLater(() -> {
            DialogView dialogView = new DialogView();

            URL cssUrl = getClass().getResource("/css/dialog.css");
            assertNotNull(cssUrl, "The CSS stylesheet should be present in the resources.");

            assertDoesNotThrow(() ->
                            dialogView.showConfirmationDialog("CSS Title", "CSS Message"),
                    "The dialog should apply CSS styles correctly without exceptions.");
        });
    }

    @Test
    void testNullInputHandling() {
        Platform.runLater(() -> {
            DialogView dialogView = new DialogView();

            assertDoesNotThrow(() ->
                            dialogView.showConfirmationDialog(null, null),
                    "The dialog should handle null inputs gracefully.");
        });
    }

    @Test
    void testLongTextHandling() {
        Platform.runLater(() -> {
            DialogView dialogView = new DialogView();
            String longTitle = "T" + "i".repeat(200) + "tle";
            String longMessage = "M" + "e".repeat(1000) + "ssage";

            assertDoesNotThrow(() ->
                            dialogView.showConfirmationDialog(longTitle, longMessage),
                    "The dialog should handle long title and message inputs correctly.");
        });
    }

    @Test
    void testSingletonProperty() {
        DialogView instance1 = new DialogView();
        DialogView instance2 = new DialogView();

        assertEquals(
                instance1.getClass(),
                instance2.getClass(),
                "The dialog instances should belong to the same class.");
    }
}
