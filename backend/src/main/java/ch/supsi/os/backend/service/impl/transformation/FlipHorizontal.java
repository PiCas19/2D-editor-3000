package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

/**
 * Represents a transformation that flips an image horizontally.
 * <p>
 * This transformation swaps pixels symmetrically along the vertical axis of the image,
 * effectively mirroring the image horizontally.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class FlipHorizontal extends Transformation {

    /**
     * Executes the horizontal flip transformation on the given image.
     * <p>
     * Each row of the image is processed by swapping pixels from the left and right sides
     * until the middle of the row is reached.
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
            for (int x = 0; x < width / 2; x++) {
                Pixel leftPixel = image.getPixel(x, y);
                Pixel rightPixel = image.getPixel(width - 1 - x, y);

                image.setPixel(x, y, rightPixel);
                image.setPixel(width - 1 - x, y, leftPixel);
            }
        }
    }

    /**
     * Retrieves the translation key for this transformation.
     * <p>
     * This key can be used for localization or identifying the transformation in a pipeline.
     * </p>
     *
     * @return the translation key, which is {@code "flip_horizontal"}
     */
    @Override
    public String getTranslationKey() {
        return "flip_horizontal";
    }
}
