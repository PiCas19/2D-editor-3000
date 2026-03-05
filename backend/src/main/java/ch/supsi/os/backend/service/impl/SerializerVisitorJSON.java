package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.domain.*;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.inject.Singleton;

import java.util.List;
import java.util.ResourceBundle;

/**
 * Implementation of the {@link ISerializerVisitor} interface for JSON serialization.
 * <p>
 * This class uses the Jackson library to serialize various domain objects into JSON format.
 * It supports objects such as {@link AboutInfo}, {@link ResourceBundle}, {@link Image}, {@link Writer},
 * {@link Transformation}, and others.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class SerializerVisitorJSON implements ISerializerVisitor {

    /**
     * Jackson {@link ObjectMapper} instance for JSON serialization.
     */
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Default constructor for {@link SerializerVisitorJSON}.
     */
    public SerializerVisitorJSON() {}

    /**
     * Serializes an {@link AboutInfo} object into JSON format.
     *
     * @param aboutInfo the about information object to serialize
     * @return the JSON representation of the about information
     */
    @Override
    public String visit(AboutInfo aboutInfo) {
        if (aboutInfo == null) {
            return "";
        }
        try {
            ObjectNode rootNode = objectMapper.createObjectNode();
            rootNode.put("version", aboutInfo.getVersion());
            rootNode.put("buildDate", aboutInfo.getBuildDate());

            ArrayNode developersArray = objectMapper.createArrayNode();
            for (Developer dev : aboutInfo.getDevelopers()) {
                ObjectNode devNode = objectMapper.createObjectNode();
                devNode.put("name", dev.getName());
                devNode.put("email", dev.getEmail());
                devNode.put("role", dev.getRole());
                developersArray.add(devNode);
            }
            rootNode.set("developers", developersArray);

            return objectMapper.writeValueAsString(rootNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Serializes a {@link ResourceBundle} object into JSON format.
     *
     * @param bundle the resource bundle to serialize
     * @return the JSON representation of the resource bundle
     */
    @Override
    public String visit(ResourceBundle bundle) {
        if (bundle == null) {
            return "";
        }
        try {
            ObjectNode rootNode = objectMapper.createObjectNode();
            ObjectNode translationsNode = objectMapper.createObjectNode();

            for (String key : bundle.keySet()) {
                translationsNode.put(key, bundle.getString(key));
            }

            rootNode.set("translations", translationsNode);
            return objectMapper.writeValueAsString(rootNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Serializes an {@link Image} object into JSON format.
     *
     * @param image the image to serialize
     * @return the JSON representation of the image
     */
    @Override
    public String visit(Image image) {
        if (image == null) {
            return "";
        }
        try {
            ObjectNode jsonNode = objectMapper.createObjectNode();
            jsonNode.put("width", image.getWidth());
            jsonNode.put("height", image.getHeight());

            ArrayNode pixelsNode = objectMapper.createArrayNode();
            for (int y = 0; y < image.getHeight(); y++) {
                ArrayNode row = objectMapper.createArrayNode();
                for (int x = 0; x < image.getWidth(); x++) {
                    row.add(image.getPixel(x, y).toString());
                }
                pixelsNode.add(row);
            }
            jsonNode.set("pixels", pixelsNode);

            return objectMapper.writeValueAsString(jsonNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Serializes a {@link List} of objects into JSON format.
     * Supports lists of {@link Writer}, {@link Developer}, and {@link Transformation}.
     *
     * @param items the list of objects to serialize
     * @return the JSON representation of the list
     */
    @Override
    public String visit(List<?> items) {
        if (items == null) {
            return "";
        }
        try {
            ObjectNode rootNode = objectMapper.createObjectNode();
            ArrayNode arrayNode = objectMapper.createArrayNode();

            if (!items.isEmpty()) {
                for (Object item : items) {
                    if (item instanceof Writer) {
                        Writer writer = (Writer) item;
                        ObjectNode itemNode = objectMapper.createObjectNode();
                        itemNode.put("key", writer.getKey());
                        itemNode.put("description", writer.getDescription());
                        itemNode.put("classPath", writer.getClassPath());
                        arrayNode.add(itemNode);
                    } else if (item instanceof Developer) {
                        Developer dev = (Developer) item;
                        ObjectNode itemNode = objectMapper.createObjectNode();
                        itemNode.put("name", dev.getName());
                        itemNode.put("email", dev.getEmail());
                        itemNode.put("role", dev.getRole());
                        arrayNode.add(itemNode);
                    } else if (item instanceof Transformation) {
                        Transformation trans = (Transformation) item;
                        ObjectNode itemNode = objectMapper.createObjectNode();
                        itemNode.put("@class", item.getClass().getName());
                        itemNode.put("translationKey", trans.getTranslationKey());
                        itemNode.put("type", trans.getType());
                        itemNode.put("classPath", trans.getClassPath());
                        arrayNode.add(itemNode);
                    }
                }
            }

            rootNode.set(determineArrayName(items), arrayNode);
            return objectMapper.writeValueAsString(rootNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Determines the array name for a list of items based on their type.
     *
     * @param items the list of items
     * @return the name of the array for the items
     */
    private String determineArrayName(List<?> items) {
        if (!items.isEmpty()) {
            Object first = items.get(0);
            if (first instanceof Developer) return "developers";
            if (first instanceof Transformation) return "transformations";
            if (first instanceof Writer) return "writers";
        }
        return "items";
    }

    /**
     * Serializes a {@link RequestResponse} object into JSON format.
     *
     * @param response the request response to serialize
     * @return the JSON representation of the request response
     */
    @Override
    public String visit(RequestResponse response) {
        if (response == null) {
            return "";
        }
        try {
            ObjectNode jsonNode = objectMapper.createObjectNode();
            jsonNode.put("success", response.isSuccess());
            jsonNode.put("args", response.getArgs());
            return objectMapper.writeValueAsString(jsonNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Serializes a {@link Writer} object into JSON format.
     *
     * @param writer the writer to serialize
     * @return the JSON representation of the writer
     */
    @Override
    public String visit(Writer writer) {
        if (writer == null) {
            return "";
        }
        try {
            ObjectNode rootNode = objectMapper.createObjectNode();
            rootNode.put("key", writer.getKey());
            rootNode.put("description", writer.getDescription());
            rootNode.put("classPath", writer.getClassPath());
            return objectMapper.writeValueAsString(rootNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * Serializes a {@link Transformation} object into JSON format.
     *
     * @param transformation the transformation to serialize
     * @return the JSON representation of the transformation
     */
    @Override
    public String visit(Transformation transformation) {
        if (transformation == null) {
            return  "";
        }
        try {
            ObjectNode rootNode = objectMapper.createObjectNode();
            rootNode.put("translationKey", transformation.getTranslationKey());
            rootNode.put("type", transformation.getType());
            rootNode.put("classPath", transformation.getClassPath());
            return objectMapper.writeValueAsString(rootNode);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
