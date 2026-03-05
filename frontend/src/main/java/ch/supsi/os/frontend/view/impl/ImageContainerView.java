package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.model.api.IImageModel;
import ch.supsi.os.frontend.model.impl.domain.Image;
import ch.supsi.os.frontend.model.observer.ImageObserver;
import ch.supsi.os.frontend.view.api.IImageContainerView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

@Singleton
public class ImageContainerView implements ImageObserver, IImageContainerView {
    @FXML
    public ImageView imageView;
    @FXML
    public Label imagePlaceholder;
    @FXML
    public StackPane imageContainer;
    @FXML
    public ScrollPane scrollPane;

    private final IImageModel model;

    private double zoomFactor = 1.0;
    private static final double ZOOM_INTENSITY = 0.02;
    private javafx.scene.image.Image currentImage;

    @Inject
    public ImageContainerView(IImageModel model) {
        this.model = model;
    }

    @FXML
    public void initialize() {
        model.addObserver(this);
        setupZoom();
        setupResizing();
    }

    private void setupZoom() {
        scrollPane.addEventFilter(ScrollEvent.ANY, event -> {
            if (event.isControlDown()) {
                event.consume();
                double delta = event.getDeltaY();
                zoom(delta * ZOOM_INTENSITY);
            }
        });
    }

    private void setupResizing() {
        imageContainer.widthProperty().addListener((obs, oldVal, newVal) -> resizeImage());
        imageContainer.heightProperty().addListener((obs, oldVal, newVal) -> resizeImage());
    }

    private void resizeImage() {
        if (currentImage != null) {
            double containerWidth = imageContainer.getWidth();
            double containerHeight = imageContainer.getHeight();
            double imageWidth = currentImage.getWidth();
            double imageHeight = currentImage.getHeight();

            double widthRatio = containerWidth / imageWidth;
            double heightRatio = containerHeight / imageHeight;
            double scaleFactor = Math.min(widthRatio, heightRatio);

            imageView.setFitWidth(imageWidth * scaleFactor);
            imageView.setFitHeight(imageHeight * scaleFactor);
        }
    }

    private void zoom(double factor) {
        zoomFactor += factor;
        zoomFactor = Math.max(0.1, Math.min(10, zoomFactor)); // Limita lo zoom tra 0.1x e 10x

        imageView.setScaleX(zoomFactor);
        imageView.setScaleY(zoomFactor);
    }

    public void updateImage(Image newImage) {
        Platform.runLater(() -> {
            try {
                if (newImage != null) {
                    currentImage = imageDTOToJavaFXImage(newImage);
                    imageView.setImage(currentImage);
                    resizeImage();

                    imagePlaceholder.setVisible(false);
                    scrollPane.setVisible(true);
                    resetZoom();
                } else {
                    currentImage = null;
                    imageView.setImage(null);
                    imagePlaceholder.setVisible(true);
                    scrollPane.setVisible(false);
                }
            } catch (Exception e) {
                e.printStackTrace();
                imagePlaceholder.setVisible(true);
                scrollPane.setVisible(false);
            }
        });
    }

    private void resetZoom() {
        zoomFactor = 1.0;
        imageView.setScaleX(1);
        imageView.setScaleY(1);
    }

    public javafx.scene.image.Image imageDTOToJavaFXImage(Image image) {
        int width = image.getWidth();
        int height = image.getHeight();

        WritableImage writableImage = new WritableImage(width, height);
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = image.getPixel(x, y);
                Color color = Color.rgb((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
                pixelWriter.setColor(x, y, color);
            }
        }

        return writableImage;
    }

    @Override
    public void update(Image image) {
        updateImage(image);
    }
}