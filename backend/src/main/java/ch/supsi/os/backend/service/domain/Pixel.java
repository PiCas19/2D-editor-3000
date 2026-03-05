package ch.supsi.os.backend.service.domain;

import java.util.Objects;

/**
 * Represents a single pixel with red, green, and blue color components.
 * <p>
 * The values of the RGB components are clamped to the range [0, 255].
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Pixel {

    /**
     * The red component of the pixel.
     */
    private int red;

    /**
     * The green component of the pixel.
     */
    private int green;

    /**
     * The blue component of the pixel.
     */
    private int blue;

    /**
     * Constructs a {@link Pixel} with the specified RGB components.
     *
     * @param red   the red component (0-255)
     * @param green the green component (0-255)
     * @param blue  the blue component (0-255)
     */
    public Pixel(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    /**
     * Clamps a value to the range [0, 255].
     *
     * @param value the value to clamp
     * @return the clamped value
     */
    private int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    /**
     * Sets the red component of the pixel.
     *
     * @param red the new red component (0-255)
     */
    public void setRed(int red) {
        this.red = clamp(red);
    }

    /**
     * Sets the green component of the pixel.
     *
     * @param green the new green component (0-255)
     */
    public void setGreen(int green) {
        this.green = clamp(green);
    }

    /**
     * Sets the blue component of the pixel.
     *
     * @param blue the new blue component (0-255)
     */
    public void setBlue(int blue) {
        this.blue = clamp(blue);
    }

    /**
     * Retrieves the red component of the pixel.
     *
     * @return the red component
     */
    public int getRed() {
        return red;
    }

    /**
     * Retrieves the green component of the pixel.
     *
     * @return the green component
     */
    public int getGreen() {
        return green;
    }

    /**
     * Retrieves the blue component of the pixel.
     *
     * @return the blue component
     */
    public int getBlue() {
        return blue;
    }

    /**
     * Creates a black pixel (RGB: 0, 0, 0).
     *
     * @return a {@link Pixel} representing black
     */
    public static Pixel blackPixel() {
        return new Pixel(0, 0, 0);
    }

    /**
     * Creates a white pixel (RGB: 255, 255, 255).
     *
     * @return a {@link Pixel} representing white
     */
    public static Pixel whitePixel() {
        return new Pixel(255, 255, 255);
    }

    /**
     * Checks if this pixel is equal to another object.
     *
     * @param o the object to compare
     * @return {@code true} if the object is a {@link Pixel} with the same RGB values, {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pixel pixel)) return false;
        return red == pixel.red && green == pixel.green && blue == pixel.blue;
    }

    /**
     * Returns a string representation of the pixel in its hexadecimal RGB format.
     *
     * @return the string representation of the pixel
     */
    @Override
    public String toString() {
        return String.valueOf((red << 16) | (green << 8) | blue);
    }

    /**
     * Computes a hash code for the pixel based on its RGB components.
     *
     * @return the hash code of the pixel
     */
    @Override
    public int hashCode() {
        return Objects.hash(red, green, blue);
    }
}
