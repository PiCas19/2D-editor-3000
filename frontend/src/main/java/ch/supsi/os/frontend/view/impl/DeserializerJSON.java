package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.model.impl.domain.*;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.*;

/**
 * The {@code DeserializerJSON} class implements the {@link IDeserializer} interface
 * and provides methods for converting JSON strings into application-specific domain objects.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Deserialize JSON strings into {@link Image}, {@link RequestResponse},
 *       {@link Transformation}, {@link Writer}, {@link AboutInfo}, and {@link ResourceBundle} objects.</li>
 *   <li>Ensure proper handling of JSON structures and data integrity during deserialization.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring a single instance is used
 * throughout the application.</p>
 *
 * @see IDeserializer
 * @see ObjectMapper
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class DeserializerJSON implements IDeserializer {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Constructs a {@code DeserializerJSON} instance.
     */
    @Inject
    public DeserializerJSON() {
    }

    /**
     * Deserializes a JSON string into an {@link Image} object.
     *
     * @param json the JSON string representing an image
     * @return the deserialized {@link Image} object
     * @throws JsonProcessingException if an error occurs during JSON processing
     */
    @Override
    public Image toImage(String json) throws JsonProcessingException {
        ObjectNode jsonNode = (ObjectNode) objectMapper.readTree(json);
        ArrayNode pixelsNode = (ArrayNode) jsonNode.get("pixels");

        int height = pixelsNode.size();
        int width = height > 0 ? pixelsNode.get(0).size() : 0;
        int[][] pixels = new int[height][width];

        for (int y = 0; y < height; y++) {
            ArrayNode row = (ArrayNode) pixelsNode.get(y);
            for (int x = 0; x < width; x++) {
                pixels[y][x] = row.get(x).asInt();
            }
        }

        return new Image(pixels);
    }

    /**
     * Deserializes a JSON string into a {@link RequestResponse} object.
     *
     * @param json the JSON string representing a request response
     * @return the deserialized {@link RequestResponse} object
     * @throws JsonProcessingException if an error occurs during JSON processing
     */
    @Override
    public RequestResponse toRequestResponse(String json) throws JsonProcessingException {
        ObjectNode jsonNode = (ObjectNode) objectMapper.readTree(json);
        return new RequestResponse(
                jsonNode.get("success").asBoolean(),
                jsonNode.get("args").asText()
        );
    }

    /**
     * Deserializes a JSON string into a list of {@link Transformation} objects.
     *
     * @param json the JSON string representing a list of transformations
     * @return the deserialized list of {@link Transformation} objects
     * @throws JsonProcessingException if an error occurs during JSON processing
     */
    @Override
    public List<Transformation> toTransformationList(String json) throws JsonProcessingException {
        ObjectNode rootNode = (ObjectNode) objectMapper.readTree(json);
        JsonNode transformationsNode = rootNode.get("transformations");
        ArrayNode transformationsArrayNode = (ArrayNode) transformationsNode;
        List<Transformation> transformations = new ArrayList<>();
        if (transformationsArrayNode != null && transformationsArrayNode.isArray()) {
            for (JsonNode node : transformationsArrayNode) {
                Transformation transformation = new Transformation(
                        node.get("translationKey").asText(),
                        node.get("type").asText()
                );
                transformations.add(transformation);
            }
        }
        return transformations;
    }

    /**
     * Deserializes a JSON string into a list of {@link Writer} objects.
     *
     * @param json the JSON string representing a list of writers
     * @return the deserialized list of {@link Writer} objects
     * @throws JsonProcessingException if an error occurs during JSON processing
     */
    @Override
    public List<Writer> toWriterList(String json) throws JsonProcessingException {
        ObjectNode rootNode = (ObjectNode) objectMapper.readTree(json);
        JsonNode writersNode = rootNode.get("writers");
        ArrayNode writersArrayNode = (ArrayNode) writersNode;
        List<Writer> writers = new ArrayList<>();
        if (writersArrayNode != null && writersArrayNode.isArray()) {
            for (JsonNode node : writersArrayNode) {
                Writer writer = new Writer(
                        node.get("key").asText(),
                        node.get("description").asText()
                );
                writers.add(writer);
            }
        }
        return writers;
    }

    /**
     * Deserializes a JSON string into an {@link AboutInfo} object.
     *
     * @param json the JSON string representing about information
     * @return the deserialized {@link AboutInfo} object
     * @throws JsonProcessingException if an error occurs during JSON processing
     */
    @Override
    public AboutInfo toAboutInfo(String json) throws JsonProcessingException {
        ObjectNode rootNode = (ObjectNode) objectMapper.readTree(json);
        String version = rootNode.get("version").asText();
        String buildDate = rootNode.get("buildDate").asText();

        ArrayNode developersNode = (ArrayNode) rootNode.get("developers");
        List<Developer> developers = new ArrayList<>();

        if (developersNode != null && developersNode.isArray()) {
            for (JsonNode node : developersNode) {
                Developer developer = new Developer(
                        node.get("name").asText(),
                        node.get("email").asText(),
                        node.get("role").asText()
                );
                developers.add(developer);
            }
        }

        return new AboutInfo(version, buildDate, developers);
    }

    /**
     * Deserializes a JSON string into a {@link ResourceBundle} object.
     *
     * @param json the JSON string representing translations
     * @return the deserialized {@link ResourceBundle} object
     * @throws JsonProcessingException if an error occurs during JSON processing
     */
    @Override
    public ResourceBundle toResourceBundle(String json) throws JsonProcessingException {
        ResourceBundle bundle;
        try {
            JsonNode root = objectMapper.readTree(json);
            JsonNode translations = root.get("translations");

            Map<String, String> translationMap = new HashMap<>();
            translations.fields().forEachRemaining(entry ->
                    translationMap.put(entry.getKey(), entry.getValue().asText())
            );

            bundle = new ResourceBundle() {
                @Override
                protected Object handleGetObject(String key) {
                    return translationMap.get(key);
                }

                @Override
                public Enumeration<String> getKeys() {
                    return Collections.enumeration(translationMap.keySet());
                }
            };
        } catch (Exception e) {
            e.printStackTrace();
            bundle = new ListResourceBundle() {
                @Override
                protected Object[][] getContents() {
                    return new Object[0][];
                }
            };
        }
        return bundle;
    }
}
