package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.model.impl.domain.*;
import ch.supsi.os.frontend.view.impl.DeserializerJSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.*;

public class DeserializerJSONTest {

    private DeserializerJSON deserializer;

    @BeforeEach
    public void setUp() {
        deserializer = new DeserializerJSON();
    }

    @Test
    public void testToImage() throws JsonProcessingException {
        String json = """
            {
                "pixels": [
                    [1, 2, 3],
                    [4, 5, 6],
                    [7, 8, 9]
                ]
            }
        """;

        Image image = deserializer.toImage(json);
        assertNotNull(image);
        assertEquals(3, image.getWidth());
        assertEquals(3, image.getHeight());
        assertEquals(5, image.getPixel(1, 1));
    }

    @Test
    public void testToImageHandlesEmptyPixels() {
        String json = """
            {
                "pixels": []
            }
        """;

        Exception exception = assertThrows(ArrayIndexOutOfBoundsException.class, () -> deserializer.toImage(json));
        assertEquals("Index 0 out of bounds for length 0", exception.getMessage());
    }

    @Test
    public void testToImageWithInvalidJson() {
        String invalidJson = """
            {
                "pixels": "not an array"
            }
        """;

        assertThrows(ClassCastException.class, () -> deserializer.toImage(invalidJson));
    }

    @Test
    public void testToRequestResponse() throws JsonProcessingException {
        String json = """
            {
                "success": true,
                "args": "Some args"
            }
        """;

        RequestResponse response = deserializer.toRequestResponse(json);
        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("Some args", response.getArgs());
    }


    @Test
    public void testToTransformationList() throws JsonProcessingException {
        String json = """
            {
                "transformations": [
                    { "translationKey": "key1", "type": "type1" },
                    { "translationKey": "key2", "type": "type2" }
                ]
            }
        """;

        List<Transformation> transformations = deserializer.toTransformationList(json);
        assertNotNull(transformations);
        assertEquals(2, transformations.size());
        assertEquals("key1", transformations.get(0).getTranslationKey());
        assertEquals("type2", transformations.get(1).getType());
    }

    @Test
    public void testToWriterList() throws JsonProcessingException {
        String json = """
            {
                "writers": [
                    { "key": "writer1", "description": "desc1" },
                    { "key": "writer2", "description": "desc2" }
                ]
            }
        """;

        List<Writer> writers = deserializer.toWriterList(json);
        assertNotNull(writers);
        assertEquals(2, writers.size());
        assertEquals("writer1", writers.get(0).getKey());
        assertEquals("desc2", writers.get(1).getDescription());
    }

    @Test
    public void testToAboutInfo() throws JsonProcessingException {
        String json = """
            {
                "version": "1.0.0",
                "buildDate": "2024-12-15",
                "developers": [
                    { "name": "Alice", "email": "alice@example.com", "role": "developer" },
                    { "name": "Bob", "email": "bob@example.com", "role": "manager" }
                ]
            }
        """;

        AboutInfo aboutInfo = deserializer.toAboutInfo(json);
        assertNotNull(aboutInfo);
        assertEquals("1.0.0", aboutInfo.getVersion());
        assertEquals("2024-12-15", aboutInfo.getBuildDate());
        assertEquals(2, aboutInfo.getDevelopers().size());
        assertEquals("Alice", aboutInfo.getDevelopers().get(0).getName());
    }

    @Test
    public void testToResourceBundle() throws JsonProcessingException {
        String json = """
            {
                "translations": {
                    "key1": "value1",
                    "key2": "value2"
                }
            }
        """;

        ResourceBundle bundle = deserializer.toResourceBundle(json);
        assertNotNull(bundle);
        assertEquals("value1", bundle.getString("key1"));
        assertEquals("value2", bundle.getString("key2"));
    }

    @Test
    public void testToResourceBundleWithInvalidJson() {
        String invalidJson = """
            { invalid }
        """;

        ResourceBundle bundle = assertDoesNotThrow(() -> deserializer.toResourceBundle(invalidJson));
        assertNotNull(bundle);
        assertFalse(bundle.getKeys().hasMoreElements());
    }

    @Test
    public void testToResourceBundleGetKeys() throws JsonProcessingException {
        String json = """
            {
                "translations": {
                    "key1": "value1",
                    "key2": "value2"
                }
            }
        """;

        ResourceBundle bundle = deserializer.toResourceBundle(json);
        assertNotNull(bundle);
        List<String> keys = Collections.list(bundle.getKeys());
        assertTrue(keys.contains("key1"));
        assertTrue(keys.contains("key2"));
    }
}
