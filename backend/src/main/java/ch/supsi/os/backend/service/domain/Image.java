package ch.supsi.os.backend.service.domain;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;

import java.util.Arrays;
import java.util.Objects;

/**
 * Represents an image as a grid of {@link Pixel} objects with width and height dimensions.
 * <p>
 * This class provides methods for accessing and modifying pixels, resizing the image, and
 * handling metadata such as the default file path and extension. It also implements the
 * {@link Visitable} interface, allowing the use of the Visitor design pattern for serialization.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Image implements Visitable {

    /**
     * The 2D array of pixels representing the image.
     */
    private Pixel[][] pixels;

    /**
     * The width of the image in pixels.
     */
    private int width;

    /**
     * The height of the image in pixels.
     */
    private int height;

    /**
     * The default file path where the image can be saved.
     */
    private String defaultPath;

    /**
     * The default file extension for the image format.
     */
    private String defaultExtension;

    /**
     * Constructs an {@link Image} with the specified dimensions.
     * <p>
     * Initializes all pixels to black.
     * </p>
     *
     * @param width  the width of the image in pixels
     * @param height the height of the image in pixels
     * @throws IllegalArgumentException if the width or height is not positive
     */
    public Image(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }
        this.width = width;
        this.height = height;
        this.pixels = new Pixel[height][width];
        initializePixels();
    }

    /**
     * Gets the default file path for the image.
     *
     * @return the default file path
     */
    public String getDefaultPath() {
        return defaultPath;
    }

    /**
     * Sets the default file path for the image.
     *
     * @param defaultPath the default file path
     */
    public void setDefaultPath(String defaultPath) {
        this.defaultPath = defaultPath;
    }

    /**
     * Gets the default file extension for the image format.
     *
     * @return the default file extension
     */
    public String getDefaultExtension() {
        return defaultExtension;
    }

    /**
     * Sets the default file extension for the image format.
     *
     * @param defaultExtension the default file extension
     */
    public void setDefaultExtension(String defaultExtension) {
        this.defaultExtension = defaultExtension;
    }

    /**
     * Initializes all pixels in the image to black.
     */
    private void initializePixels() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[y][x] = Pixel.blackPixel();
            }
        }
    }

    /**
     * Sets the pixel at the specified coordinates.
     *
     * @param x     the x-coordinate of the pixel
     * @param y     the y-coordinate of the pixel
     * @param pixel the {@link Pixel} to set
     * @throws IllegalArgumentException if the coordinates are out of bounds
     */
    public void setPixel(int x, int y, Pixel pixel) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IllegalArgumentException("Coordinates out of bounds");
        }
        pixels[y][x] = pixel;
    }

    /**
     * Gets the pixel at the specified coordinates.
     *
     * @param x the x-coordinate of the pixel
     * @param y the y-coordinate of the pixel
     * @return the {@link Pixel} at the specified coordinates
     * @throws IllegalArgumentException if the coordinates are out of bounds
     */
    public Pixel getPixel(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IllegalArgumentException("Coordinates out of bounds");
        }
        return pixels[y][x];
    }

    /**
     * Gets the width of the image in pixels.
     *
     * @return the width of the image
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the image in pixels.
     *
     * @return the height of the image
     */
    public int getHeight() {
        return height;
    }

    /**
     * Returns a deep copy of the image's pixel grid.
     *
     * @return a 2D array of {@link Pixel} objects representing the copied grid
     */
    public Pixel[][] getPixelsCopy() {
        Pixel[][] copy = new Pixel[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                copy[y][x] = new Pixel(pixels[y][x].getRed(), pixels[y][x].getGreen(), pixels[y][x].getBlue());
            }
        }
        return copy;
    }

    /**
     * Resizes the image to the specified dimensions.
     * <p>
     * Pixels outside the new dimensions are truncated, and new pixels are initialized to black.
     * </p>
     *
     * @param width  the new width of the image
     * @param height the new height of the image
     * @throws IllegalArgumentException if the width or height is not positive
     */
    public void resize(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("New width and height must be positive");
        }

        Pixel[][] newPixels = new Pixel[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                newPixels[y][x] = Pixel.blackPixel();
            }
        }
        for (int y = 0; y < Math.min(this.height, height); y++) {
            for (int x = 0; x < Math.min(this.width, width); x++) {
                newPixels[y][x] = pixels[y][x];
            }
        }

        this.width = width;
        this.height = height;
        this.pixels = newPixels;
    }

    /**
     * Compares this image to another object for equality.
     *
     * @param o the object to compare
     * @return {@code true} if the objects are equal, {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Image image)) return false;
        return width == image.width && height == image.height && Objects.deepEquals(pixels, image.pixels);
    }

    /**
     * Computes a hash code for the image.
     *
     * @return the hash code of the image
     */
    @Override
    public int hashCode() {
        return Objects.hash(Arrays.deepHashCode(pixels), width, height);
    }

    /**
     * Accepts an {@link ISerializerVisitor} to process or serialize the image.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     */
    @Override
    public String accept(ISerializerVisitor visitor) {
        return visitor.visit(this);
    }
}
