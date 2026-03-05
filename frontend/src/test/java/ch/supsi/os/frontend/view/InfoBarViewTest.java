package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.view.impl.InfoBarView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Label;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class InfoBarViewTest {

    private InfoBarView infoBarView;

    @BeforeAll
    static void initJFX() {
        new JFXPanel(); // Initialize JavaFX Toolkit
    }

    @BeforeEach
    void setUp() throws Exception {
        infoBarView = new InfoBarView();

        // Use reflection to initialize the private `statusLabel` field
        Field statusLabelField = InfoBarView.class.getDeclaredField("statusLabel");
        statusLabelField.setAccessible(true);
        statusLabelField.set(infoBarView, new Label());
    }

    @Test
    void testConstructor() {
        assertNotNull(infoBarView, "InfoBarView instance should not be null.");
    }

    @Test
    void testUpdateStatus() {
        Platform.runLater(() -> {
            try {
                String testStatus = "Test Status";

                // Call the `update` method to set the status
                infoBarView.update(testStatus);

                // Use reflection to access the private `statusLabel` field
                Field statusLabelField = InfoBarView.class.getDeclaredField("statusLabel");
                statusLabelField.setAccessible(true);
                Label statusLabel = (Label) statusLabelField.get(infoBarView);

                assertEquals(testStatus, statusLabel.getText(), "Status label should display the updated status.");
            } catch (Exception e) {
                fail("Exception while testing update status: " + e.getMessage());
            }
        });

        waitForFX();
    }

    @Test
    void testUpdateWithNull() {
        Platform.runLater(() -> {
            try {
                // Call the `update` method with null
                infoBarView.update(null);

                // Use reflection to access the private `statusLabel` field
                Field statusLabelField = InfoBarView.class.getDeclaredField("statusLabel");
                statusLabelField.setAccessible(true);
                Label statusLabel = (Label) statusLabelField.get(infoBarView);

                assertNull(statusLabel.getText(), "Status label should be null when updating with null.");
            } catch (Exception e) {
                fail("Exception while testing update with null: " + e.getMessage());
            }
        });

        waitForFX();
    }

    private void waitForFX() {
        try {
            Thread.sleep(200); // Wait for JavaFX updates to complete
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
