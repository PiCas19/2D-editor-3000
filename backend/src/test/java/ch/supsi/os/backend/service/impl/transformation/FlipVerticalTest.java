package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.config.service.transformation.FlipVerticalTestModule;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FlipVerticalTest {

    @Inject
    private Transformation transformation;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new FlipVerticalTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testGetTranslationKey() {
        assertEquals("flip_vertical", transformation.getTranslationKey());
    }

    @Test
    void testExecuteNullImage() {
        transformation.execute(null);
    }

    @Test
    void testExecuteEvenHeight() {
        Image image = new Image(2,2);
        image.setPixel(0,0,new Pixel(10,10,10));
        image.setPixel(0,1,new Pixel(20,20,20));
        transformation.execute(image);
        assertEquals(new Pixel(20,20,20), image.getPixel(0,0));
        assertEquals(new Pixel(10,10,10), image.getPixel(0,1));
    }

    @Test
    void testExecuteOddHeight() {
        Image image = new Image(1,3);
        image.setPixel(0,0,new Pixel(1,1,1));
        image.setPixel(0,2,new Pixel(2,2,2));
        transformation.execute(image);
        assertEquals(new Pixel(2,2,2), image.getPixel(0,0));
        assertEquals(new Pixel(1,1,1), image.getPixel(0,2));
    }
}
