package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.config.service.FlipHorizontalTestModule;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class FlipHorizontalTest {

    @Inject
    private FlipHorizontal flipHorizontal;

    @Inject
    private ISerializerVisitor visitorMock;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new FlipHorizontalTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testExecuteNullImage() {
        flipHorizontal.execute(null);
        // No exception, no action, just coverage
    }

    @Test
    void testExecuteEvenWidth() {
        Image image = new Image(4,2);
        image.setPixel(0,0,new Pixel(10,10,10));
        image.setPixel(3,0,new Pixel(20,20,20));
        image.setPixel(0,1,new Pixel(30,30,30));
        image.setPixel(3,1,new Pixel(40,40,40));

        flipHorizontal.execute(image);

        Pixel p00 = image.getPixel(0,0);
        assertEquals(20, p00.getRed());
        assertEquals(20, p00.getGreen());
        assertEquals(20, p00.getBlue());

        Pixel p30 = image.getPixel(3,0);
        assertEquals(10, p30.getRed());
        assertEquals(10, p30.getGreen());
        assertEquals(10, p30.getBlue());

        Pixel p01 = image.getPixel(0,1);
        assertEquals(40, p01.getRed());
        Pixel p31 = image.getPixel(3,1);
        assertEquals(30, p31.getRed());
    }

    @Test
    void testExecuteOddWidth() {
        Image image = new Image(3,1);
        image.setPixel(0,0,new Pixel(10,10,10));
        image.setPixel(2,0,new Pixel(20,20,20));

        flipHorizontal.execute(image);

        Pixel p00 = image.getPixel(0,0);
        assertEquals(20, p00.getRed());
        Pixel p20 = image.getPixel(2,0);
        assertEquals(10, p20.getRed());

        Pixel p10 = image.getPixel(1,0);
        assertEquals(0, p10.getRed());
    }

    @Test
    void testGetTranslationKey() {
        assertEquals("flip_horizontal", flipHorizontal.getTranslationKey());
    }

    @Test
    void testAccept() throws Exception {
        when(visitorMock.visit(flipHorizontal)).thenReturn("visited");
        String result = flipHorizontal.accept(visitorMock);
        assertEquals("visited", result);
        verify(visitorMock, times(1)).visit(flipHorizontal);
    }

    @Test
    void testGetTypeAndClassPath() {
        assertNull(flipHorizontal.getType());
        assertNull(flipHorizontal.getClassPath());
    }
}
