package ch.supsi.os.backend.service.domain;

import ch.supsi.os.backend.config.service.domain.ImageTestModule;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ImageTest {
    private Injector injector;
    private ISerializerVisitor visitor;

    @BeforeEach
    void setUp() {
        injector = Guice.createInjector(new ImageTestModule());
        visitor = injector.getInstance(ISerializerVisitor.class);
    }

    @Test
    void testConstructor() {
        Image image = new Image(10, 15);
        assertEquals(10, image.getWidth());
        assertEquals(15, image.getHeight());
        assertThrows(IllegalArgumentException.class, () -> new Image(0, 15));
        assertThrows(IllegalArgumentException.class, () -> new Image(10, 0));
        assertThrows(IllegalArgumentException.class, () -> new Image(-5, 15));
    }

    @Test
    void testDefaultPathAndExtension() {
        Image image = new Image(10, 15);
        assertNull(image.getDefaultPath());
        assertNull(image.getDefaultExtension());

        image.setDefaultPath("test/path");
        image.setDefaultExtension(".jpg");

        assertEquals("test/path", image.getDefaultPath());
        assertEquals(".jpg", image.getDefaultExtension());
    }

    @Test
    void testSetAndGetPixel() {
        Image image = new Image(10, 15);
        Pixel pixel = new Pixel(100, 150, 200);

        image.setPixel(5, 7, pixel);
        assertEquals(pixel, image.getPixel(5, 7));

        assertThrows(IllegalArgumentException.class, () -> image.setPixel(-1, 7, pixel));
        assertThrows(IllegalArgumentException.class, () -> image.setPixel(10, 7, pixel));
        assertThrows(IllegalArgumentException.class, () -> image.setPixel(5, -1, pixel));
        assertThrows(IllegalArgumentException.class, () -> image.setPixel(5, 15, pixel));

        assertThrows(IllegalArgumentException.class, () -> image.getPixel(-1, 7));
        assertThrows(IllegalArgumentException.class, () -> image.getPixel(10, 7));
        assertThrows(IllegalArgumentException.class, () -> image.getPixel(5, -1));
        assertThrows(IllegalArgumentException.class, () -> image.getPixel(5, 15));
    }

    @Test
    void testGetPixelsCopy() {
        Image image = new Image(3, 3);
        Pixel pixel = new Pixel(100, 150, 200);
        image.setPixel(1, 1, pixel);

        Pixel[][] copy = image.getPixelsCopy();
        assertEquals(pixel.getRed(), copy[1][1].getRed());
        assertEquals(pixel.getGreen(), copy[1][1].getGreen());
        assertEquals(pixel.getBlue(), copy[1][1].getBlue());

        copy[1][1] = new Pixel(0, 0, 0);
        assertNotEquals(copy[1][1], image.getPixel(1, 1));
    }

    @Test
    void testResize() {
        Image image = new Image(3, 3);
        Pixel pixel = new Pixel(100, 150, 200);
        image.setPixel(1, 1, pixel);

        image.resize(5, 5);
        assertEquals(5, image.getWidth());
        assertEquals(5, image.getHeight());
        assertEquals(pixel, image.getPixel(1, 1));

        image.resize(2, 2);
        assertEquals(2, image.getWidth());
        assertEquals(2, image.getHeight());
        assertEquals(pixel, image.getPixel(1, 1));

        assertThrows(IllegalArgumentException.class, () -> image.resize(0, 5));
        assertThrows(IllegalArgumentException.class, () -> image.resize(5, 0));
        assertThrows(IllegalArgumentException.class, () -> image.resize(-5, 5));
    }

    @Test
    void testEquals() {
        Image image1 = new Image(3, 3);
        Image image2 = new Image(3, 3);
        Image image3 = new Image(4, 4);

        assertEquals(image1, image2);
        assertNotEquals(image1, image3);
        assertNotEquals(image1, null);
        assertNotEquals(image1, new Object());
        assertEquals(image1, image1);

        Pixel pixel = new Pixel(100, 150, 200);
        image1.setPixel(1, 1, pixel);
        assertNotEquals(image1, image2);
    }

    @Test
    void testHashCode() {
        Image image1 = new Image(3, 3);
        Image image2 = new Image(3, 3);

        assertEquals(image1.hashCode(), image2.hashCode());

        Pixel pixel = new Pixel(100, 150, 200);
        image1.setPixel(1, 1, pixel);
        assertNotEquals(image1.hashCode(), image2.hashCode());
    }

    @Test
    void testAccept() {
        Image image = new Image(3, 3);
        when(visitor.visit(image)).thenReturn("serialized");

        String result = image.accept(visitor);

        assertEquals("serialized", result);
        verify(visitor).visit(image);
    }
}