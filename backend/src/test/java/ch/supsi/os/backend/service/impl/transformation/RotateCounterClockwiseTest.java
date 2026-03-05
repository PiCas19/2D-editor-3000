package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.config.service.transformation.RotateCounterClockwiseTestModule;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RotateCounterClockwiseTest {

    @Inject
    private Transformation transformation;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new RotateCounterClockwiseTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testGetTranslationKey() {
        assertEquals("rotate_counterclockwise", transformation.getTranslationKey());
    }

    @Test
    void testExecuteNullImage() {
        transformation.execute(null);
    }
    @Test
    void testExecute() {
        Image image = new Image(2,3);
        image.setPixel(0,0,new Pixel(10,10,10));
        image.setPixel(1,2,new Pixel(20,20,20));
        transformation.execute(image);
        assertEquals(3, image.getWidth());
        assertEquals(2, image.getHeight());
        assertEquals(new Pixel(10,10,10), image.getPixel(0,1));
        assertEquals(new Pixel(20,20,20), image.getPixel(2,0));
    }
}
