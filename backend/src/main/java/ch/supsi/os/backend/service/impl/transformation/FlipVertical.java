package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

/**
 * Represents a transformation that flips an image vertically.
 * <p>
 * This transformation swaps pixels symmetrically along the horizontal axis of the image,
 * effectively mirroring the image vertically.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class FlipVertical extends Transformation {

    /**
     * Executes the vertical flip transformation on the given image.
     * <p>
     * Each column of the image is processed by swapping pixels from the top and bottom sides
     * until the middle of the column is reached.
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

        for (int y = 0; y < height / 2; y++) {
            for (int x = 0; x < width; x++) {
                Pixel topPixel = image.getPixel(x, y);
                Pixel bottomPixel = image.getPixel(x, height - 1 - y);

                image.setPixel(x, y, bottomPixel);
                image.setPixel(x, height - 1 - y, topPixel);
            }
        }
    }

    /**
     * Retrieves the translation key for this transformation.
     * <p>
     * This key can be used for localization or identifying the transformation in a pipeline.
     * </p>
     *
     * @return the translation key, which is {@code "flip_vertical"}
     */
    @Override
    public String getTranslationKey() {
        return "flip_vertical";
    }
}
