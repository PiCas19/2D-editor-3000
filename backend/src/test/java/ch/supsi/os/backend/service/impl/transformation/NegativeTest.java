package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.config.service.transformation.NegativeTestModule;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NegativeTest {

    @Inject
    private Transformation transformation;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new NegativeTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testGetTranslationKey() {
        assertEquals("negative", transformation.getTranslationKey());
    }

    @Test
    void testExecuteNullImage() {
        transformation.execute(null);
    }

    @Test
    void testExecute() {
        Image image = new Image(2,1);
        image.setPixel(0,0,new Pixel(10,20,30));
        transformation.execute(image);
        Pixel p = image.getPixel(0,0);
        assertEquals(new Pixel(245,235,225), p);
    }
}
