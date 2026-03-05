package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.impl.domain.Image;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ImageTest {

    @Test
    void testConstructorAndGetters() {
        int[][] pixels = {
                {1, 2, 3},
                {4, 5, 6}
        };
        Image image = new Image(pixels);

        assertEquals(3, image.getWidth());
        assertEquals(2, image.getHeight());
    }

    @Test
    void testGetPixelWithinBounds() {
        int[][] pixels = {
                {10, 20},
                {30, 40}
        };
        Image image = new Image(pixels);

        assertEquals(10, image.getPixel(0, 0));
        assertEquals(40, image.getPixel(1, 1));
    }

    @Test
    void testGetPixelOutOfBounds() {
        int[][] pixels = {
                {1, 2},
                {3, 4}
        };
        Image image = new Image(pixels);

        assertThrows(IllegalArgumentException.class, () -> image.getPixel(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> image.getPixel(0, -1));
        assertThrows(IllegalArgumentException.class, () -> image.getPixel(2, 0));
        assertThrows(IllegalArgumentException.class, () -> image.getPixel(0, 2));
    }
}
