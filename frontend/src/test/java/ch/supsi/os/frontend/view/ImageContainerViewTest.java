package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.view.impl.ImageContainerView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.mock;

public class ImageContainerViewTest {

    private ImageContainerView imageContainerView;

    @BeforeAll
    static void initJFX() {
        new JFXPanel();
    }

    @BeforeEach
    void setUp() {

        imageContainerView = mock(ImageContainerView.class);
        imageContainerView.imageView = new ImageView();
        imageContainerView.imageContainer = new StackPane();
        imageContainerView.scrollPane = new ScrollPane();
    }

    @Test
    void testZoom() throws Exception {
        Platform.runLater(() -> {
            try {
                Method zoomMethod = ImageContainerView.class.getDeclaredMethod("zoom", double.class);
                zoomMethod.setAccessible(true);

                imageContainerView.imageView.setScaleX(1.0);
                imageContainerView.imageView.setScaleY(1.0);

                zoomMethod.invoke(imageContainerView, 0.5);
                assertEquals(1.5, imageContainerView.imageView.getScaleX());
                assertEquals(1.5, imageContainerView.imageView.getScaleY());

                zoomMethod.invoke(imageContainerView, -0.5);
                assertEquals(1.0, imageContainerView.imageView.getScaleX());
                assertEquals(1.0, imageContainerView.imageView.getScaleY());
            } catch (Exception e) {
                fail("Exception while testing zoom: " + e.getMessage());
            }
        });
        waitForFX();
    }

    @Test
    void testResizeImage() throws Exception {
        Platform.runLater(() -> {
            try {
                Method resizeImageMethod = ImageContainerView.class.getDeclaredMethod("resizeImage");
                resizeImageMethod.setAccessible(true);

                Field currentImageField = ImageContainerView.class.getDeclaredField("currentImage");
                currentImageField.setAccessible(true);
                javafx.scene.image.Image mockImage = new javafx.scene.image.Image("file:mock.png", 200, 100, false, false);
                currentImageField.set(imageContainerView, mockImage);

                imageContainerView.imageContainer.setPrefSize(400, 200);
                resizeImageMethod.invoke(imageContainerView);

                assertEquals(400, imageContainerView.imageView.getFitWidth(), "ImageView width should match container width.");
                assertEquals(200, imageContainerView.imageView.getFitHeight(), "ImageView height should match container height.");
            } catch (Exception e) {
                fail("Exception while testing resizeImage: " + e.getMessage());
            }
        });
        waitForFX();
    }

    @Test
    void testResetZoom() throws Exception {
        Platform.runLater(() -> {
            try {
                Method resetZoomMethod = ImageContainerView.class.getDeclaredMethod("resetZoom");
                resetZoomMethod.setAccessible(true);

                imageContainerView.imageView.setScaleX(2.0);
                imageContainerView.imageView.setScaleY(2.0);

                resetZoomMethod.invoke(imageContainerView);

                assertEquals(1.0, imageContainerView.imageView.getScaleX(), "Zoom X should reset to 1.");
                assertEquals(1.0, imageContainerView.imageView.getScaleY(), "Zoom Y should reset to 1.");
            } catch (Exception e) {
                fail("Exception while testing resetZoom: " + e.getMessage());
            }
        });
        waitForFX();
    }

    private void waitForFX() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
