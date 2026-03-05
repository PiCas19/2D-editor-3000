package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

/**
 * Represents a transformation that rotates an image 90 degrees clockwise.
 * <p>
 * This transformation creates a new image with swapped width and height dimensions,
 * and sets the pixels in their new rotated positions.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class RotateClockwise extends Transformation {

    /**
     * Executes the clockwise rotation transformation on the given image.
     * <p>
     * The transformation creates a new rotated image, resizes the original image
     * to match the new dimensions, and copies the rotated pixels back to the original image.
     * </p>
     *
     * @param image the {@link Image} to transform; if {@code null}, the method does nothing
     */
    @Override
    public void execute(Image image) {
        if (image == null) {
            return;
        }

        int width = image.getWidth();
        int height = image.getHeight();

        // Create a new image with swapped dimensions
        Image rotatedImage = new Image(height, width);

        // Rotate pixels
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Pixel pixel = image.getPixel(x, y);
                rotatedImage.setPixel(height - 1 - y, x, pixel);
            }
        }

        // Resize the original image to match the rotated dimensions
        image.resize(height, width);

        // Copy the rotated pixels back to the original image
        for (int y = 0; y < rotatedImage.getHeight(); y++) {
            for (int x = 0; x < rotatedImage.getWidth(); x++) {
                image.setPixel(x, y, rotatedImage.getPixel(x, y));
            }
        }
    }

    /**
     * Retrieves the translation key for this transformation.
     * <p>
     * This key can be used for localization or identifying the transformation in a pipeline.
     * </p>
     *
     * @return the translation key, which is {@code "rotate_clockwise"}
     */
    @Override
    public String getTranslationKey() {
        return "rotate_clockwise";
    }

}
