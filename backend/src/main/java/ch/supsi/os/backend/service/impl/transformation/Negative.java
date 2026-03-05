package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

/**
 * Represents a transformation that applies a negative filter to an image.
 * <p>
 * This transformation inverts the color of each pixel in the image by subtracting
 * each RGB component from 255.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Negative extends Transformation {

    /**
     * Executes the negative transformation on the given image.
     * <p>
     * Each pixel in the image is processed by inverting its RGB components.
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

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Pixel pixel = image.getPixel(x, y);
                int r = 255 - pixel.getRed();
                int g = 255 - pixel.getGreen();
                int b = 255 - pixel.getBlue();

                image.setPixel(x, y, new Pixel(r, g, b));
            }
        }
    }

    /**
     * Retrieves the translation key for this transformation.
     * <p>
     * This key can be used for localization or identifying the transformation in a pipeline.
     * </p>
     *
     * @return the translation key, which is {@code "negative"}
     */
    @Override
    public String getTranslationKey() {
        return "negative";
    }
}
