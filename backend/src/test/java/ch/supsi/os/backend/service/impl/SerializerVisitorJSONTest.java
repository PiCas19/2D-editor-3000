package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.service.domain.*;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SerializerVisitorJSONTest {
    private SerializerVisitorJSON serializerVisitor;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        serializerVisitor = new SerializerVisitorJSON();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testVisitAboutInfo() throws Exception {
        List<Developer> developers = Arrays.asList(
                new Developer("Luca Del Curto", "lucadelcurto@gmail.com", "Developer"),
                new Developer("Pierpaolo Casati", "pierpaolocasati@gmail.com", "Developer"),
                new Developer("Mattia Christen", "mattiachristen@gmail.com", "Developer")
        );
        AboutInfo aboutInfo = new AboutInfo("1.0.0", "2024-01-01", developers);

        String result = serializerVisitor.visit(aboutInfo);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals("1.0.0", jsonNode.get("version").asText());
        assertEquals("2024-01-01", jsonNode.get("buildDate").asText());
        assertEquals(3, jsonNode.get("developers").size());
        assertEquals("Luca Del Curto", jsonNode.get("developers").get(0).get("name").asText());
        assertEquals("pierpaolocasati@gmail.com", jsonNode.get("developers").get(1).get("email").asText());
        assertEquals("Developer", jsonNode.get("developers").get(2).get("role").asText());
    }

    @Test
    void testVisitResourceBundle() throws Exception {
        ResourceBundle bundle = mock(ResourceBundle.class);
        Set<String> keys = new HashSet<>(Arrays.asList("key1", "key2"));
        when(bundle.keySet()).thenReturn(keys);
        when(bundle.getString("key1")).thenReturn("value1");
        when(bundle.getString("key2")).thenReturn("value2");

        String result = serializerVisitor.visit(bundle);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals("value1", jsonNode.get("translations").get("key1").asText());
        assertEquals("value2", jsonNode.get("translations").get("key2").asText());
    }

    @Test
    void testVisitImage() throws Exception {
        Image image = new Image(2, 2);

        image.setPixel(0, 0, new Pixel(255, 0, 0));

        image.setPixel(0, 1, new Pixel(0, 255, 0));

        image.setPixel(1, 0, new Pixel(0, 0, 255));

        image.setPixel(1, 1, Pixel.whitePixel());

        String result = serializerVisitor.visit(image);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals(2, jsonNode.get("width").asInt());
        assertEquals(2, jsonNode.get("height").asInt());
        assertEquals("16711680", jsonNode.get("pixels").get(0).get(0).asText());
        assertEquals("16777215", jsonNode.get("pixels").get(1).get(1).asText());
    }

    @Test
    void testVisitWriterList() throws Exception {
        Writer writer1 = new Writer();
        writer1.setKey("pbm");
        writer1.setDescription("Portable Bitmap");
        writer1.setClassPath("ch.supsi.writers.PBMWriter");

        Writer writer2 = new Writer();
        writer2.setKey("pgm");
        writer2.setDescription("Portable Graymap");
        writer2.setClassPath("ch.supsi.writers.PGMWriter");

        List<Writer> writers = Arrays.asList(writer1, writer2);

        String result = serializerVisitor.visit(writers);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals(2, jsonNode.get("writers").size());
        assertEquals("pbm", jsonNode.get("writers").get(0).get("key").asText());
        assertEquals("Portable Graymap", jsonNode.get("writers").get(1).get("description").asText());
    }

    @Test
    void testVisitTransformationList() throws Exception {
        List<Transformation> transformations = new ArrayList<>();
        Transformation transformation = mock(Transformation.class);
        when(transformation.getTranslationKey()).thenReturn("rotate_clockwise");
        when(transformation.getType()).thenReturn("rotate");
        when(transformation.getClassPath()).thenReturn("ch.supsi.transformations.RotateClockwise");
        transformations.add(transformation);

        String result = serializerVisitor.visit(transformations);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals(1, jsonNode.get("transformations").size());
        assertEquals("rotate_clockwise", jsonNode.get("transformations").get(0).get("translationKey").asText());
        assertEquals("rotate", jsonNode.get("transformations").get(0).get("type").asText());
    }

    @Test
    void testVisitEmptyList() throws Exception {
        List<Writer> emptyList = new ArrayList<>();
        String result = serializerVisitor.visit(emptyList);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertTrue(jsonNode.get("items").isEmpty());
    }

    @Test
    void testVisitRequestResponse() throws Exception {
        RequestResponse successResponse = RequestResponse.success("Operation completed");
        RequestResponse errorResponse = RequestResponse.error("Operation failed");

        String successResult = serializerVisitor.visit(successResponse);
        String errorResult = serializerVisitor.visit(errorResponse);

        JsonNode successNode = objectMapper.readTree(successResult);
        JsonNode errorNode = objectMapper.readTree(errorResult);

        assertTrue(successNode.get("success").asBoolean());
        assertEquals("Operation completed", successNode.get("args").asText());

        assertFalse(errorNode.get("success").asBoolean());
        assertEquals("Operation failed", errorNode.get("args").asText());
    }

    @Test
    void testVisitWriter() throws Exception {
        Writer writer = new Writer();
        writer.setKey("ppm");
        writer.setDescription("Portable Pixmap");
        writer.setClassPath("ch.supsi.writers.PPMWriter");

        String result = serializerVisitor.visit(writer);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals("ppm", jsonNode.get("key").asText());
        assertEquals("Portable Pixmap", jsonNode.get("description").asText());
        assertEquals("ch.supsi.writers.PPMWriter", jsonNode.get("classPath").asText());
    }

    @Test
    void testVisitTransformation() throws Exception {
        Transformation transformation = mock(Transformation.class);
        when(transformation.getTranslationKey()).thenReturn("flip_horizontal");
        when(transformation.getType()).thenReturn("flip");
        when(transformation.getClassPath()).thenReturn("ch.supsi.transformations.FlipHorizontal");

        String result = serializerVisitor.visit(transformation);
        JsonNode jsonNode = objectMapper.readTree(result);

        assertEquals("flip_horizontal", jsonNode.get("translationKey").asText());
        assertEquals("flip", jsonNode.get("type").asText());
        assertEquals("ch.supsi.transformations.FlipHorizontal", jsonNode.get("classPath").asText());
    }

    @Test
    void testJsonProcessingExceptionHandling() {
        AboutInfo aboutInfo = null;
        String result = serializerVisitor.visit(aboutInfo);
        assertEquals("", result);
    }
}