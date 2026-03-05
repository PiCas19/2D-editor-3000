package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.impl.domain.Transformation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class TransformationTest {

    @Test
    void testDefaultConstructor() {
        Transformation transformation = new Transformation();
        assertNull(transformation.getTranslationKey());
        assertNull(transformation.getType());
    }

    @Test
    void testParameterizedConstructorAndGetters() {
        Transformation transformation = new Transformation("rotate_clockwise", "GEOMETRIC");
        assertEquals("rotate_clockwise", transformation.getTranslationKey());
        assertEquals("GEOMETRIC", transformation.getType());
    }
}
