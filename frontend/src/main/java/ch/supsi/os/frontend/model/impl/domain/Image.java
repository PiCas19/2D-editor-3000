package ch.supsi.os.frontend.model.impl.domain;

/**
 * Represents an image with a fixed width, height, and a 2D array of pixels.
 * Each pixel is represented as an integer value, typically encoding RGB color information.
 *
 * <p>This class provides methods to retrieve the image's dimensions and individual pixel values.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Image {

    private final int width;
    private final int height;
    private final int[][] pixels;

    /**
     * Constructs an Image object using a 2D array of pixel values.
     *
     * @param pixels a 2D array of integers where each element represents a pixel value.
     *               The first dimension represents the rows (height), and the second dimension represents the columns (width).
     * @throws IllegalArgumentException if the input pixel array is empty or has inconsistent row lengths.
     */
    public Image(int[][] pixels) {
        if (pixels == null || pixels.length == 0 || pixels[0].length == 0) {
            throw new IllegalArgumentException("Pixel array must be non-empty and have consistent dimensions.");
        }
        this.pixels = pixels;
        height = pixels.length;
        width = pixels[0].length;
    }

    /**
     * Gets the width of the image.
     *
     * @return the number of columns (width) in the image.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the image.
     *
     * @return the number of rows (height) in the image.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Retrieves the value of a specific pixel in the image.
     *
     * @param x the x-coordinate (column index) of the pixel.
     * @param y the y-coordinate (row index) of the pixel.
     * @return the value of the pixel at the specified coordinates.
     * @throws IllegalArgumentException if the coordinates are out of bounds.
     */
    public int getPixel(int x, int y) {
        if (y < 0 || y >= pixels.length || x < 0 || x >= pixels[0].length) {
            throw new IllegalArgumentException("Index out of bounds");
        }
        return pixels[y][x];
    }
}
