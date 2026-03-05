package ch.supsi.os.backend.service.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PixelTest {
    @Test
    void testConstructorAndGetters() {
        Pixel pixel = new Pixel(100, 150, 200);
        assertEquals(100, pixel.getRed());
        assertEquals(150, pixel.getGreen());
        assertEquals(200, pixel.getBlue());
    }

    @Test
    void testClampValues() {
        Pixel pixel = new Pixel(-10, 300, 150);
        assertEquals(0, pixel.getRed());
        assertEquals(255, pixel.getGreen());
        assertEquals(150, pixel.getBlue());
    }

    @Test
    void testSetters() {
        Pixel pixel = new Pixel(0, 0, 0);
        pixel.setRed(100);
        pixel.setGreen(150);
        pixel.setBlue(200);

        assertEquals(100, pixel.getRed());
        assertEquals(150, pixel.getGreen());
        assertEquals(200, pixel.getBlue());
    }

    @Test
    void testSettersClamp() {
        Pixel pixel = new Pixel(0, 0, 0);
        pixel.setRed(-10);
        pixel.setGreen(300);
        pixel.setBlue(150);

        assertEquals(0, pixel.getRed());
        assertEquals(255, pixel.getGreen());
        assertEquals(150, pixel.getBlue());
    }

    @Test
    void testBlackPixel() {
        Pixel black = Pixel.blackPixel();
        assertEquals(0, black.getRed());
        assertEquals(0, black.getGreen());
        assertEquals(0, black.getBlue());
    }

    @Test
    void testWhitePixel() {
        Pixel white = Pixel.whitePixel();
        assertEquals(255, white.getRed());
        assertEquals(255, white.getGreen());
        assertEquals(255, white.getBlue());
    }

    @Test
    void testEquals() {
        Pixel pixel1 = new Pixel(100, 150, 200);
        Pixel pixel2 = new Pixel(100, 150, 200);
        Pixel pixel3 = new Pixel(200, 150, 100);

        assertEquals(pixel1, pixel2);
        assertNotEquals(pixel1, pixel3);
        assertNotEquals(pixel1, null);
        assertNotEquals(pixel1, new Object());
        assertEquals(pixel1, pixel1);
    }

    @Test
    void testHashCode() {
        Pixel pixel1 = new Pixel(100, 150, 200);
        Pixel pixel2 = new Pixel(100, 150, 200);

        assertEquals(pixel1.hashCode(), pixel2.hashCode());
    }

    @Test
    void testToString() {
        Pixel pixel = new Pixel(255, 128, 0);
        String hexString = pixel.toString();
        assertNotNull(hexString);
        assertFalse(hexString.isEmpty());
    }
}