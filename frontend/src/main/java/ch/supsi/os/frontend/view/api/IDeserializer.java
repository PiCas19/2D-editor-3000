package ch.supsi.os.frontend.view.api;

import ch.supsi.os.frontend.model.impl.domain.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;
import java.util.ResourceBundle;

/**
 * Interface for deserializing JSON strings into domain objects.
 *
 * <p>This interface provides methods to convert JSON-serialized data into various domain objects used in the application.
 * Implementations of this interface should handle the deserialization process and throw appropriate exceptions when the input is invalid.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IDeserializer {

    /**
     * Deserializes a JSON string into an {@link Image}.
     *
     * @param serializedImage the JSON string representing an image.
     * @return the {@link Image} object.
     * @throws JsonProcessingException if the JSON string cannot be parsed into an {@link Image}.
     */
    Image toImage(String serializedImage) throws JsonProcessingException;

    /**
     * Deserializes a JSON string into a {@link RequestResponse}.
     *
     * @param serializedImageResponse the JSON string representing a request response.
     * @return the {@link RequestResponse} object.
     * @throws JsonProcessingException if the JSON string cannot be parsed into a {@link RequestResponse}.
     */
    RequestResponse toRequestResponse(String serializedImageResponse) throws JsonProcessingException;

    /**
     * Deserializes a JSON string into a list of {@link Transformation}.
     *
     * @param serializedTransformationList the JSON string representing a list of transformations.
     * @return the list of {@link Transformation} objects.
     * @throws JsonProcessingException if the JSON string cannot be parsed into a list of {@link Transformation}.
     */
    List<Transformation> toTransformationList(String serializedTransformationList) throws JsonProcessingException;

    /**
     * Deserializes a JSON string into a list of {@link Writer}.
     *
     * @param serializedWriterList the JSON string representing a list of writers.
     * @return the list of {@link Writer} objects.
     * @throws JsonProcessingException if the JSON string cannot be parsed into a list of {@link Writer}.
     */
    List<Writer> toWriterList(String serializedWriterList) throws JsonProcessingException;

    /**
     * Deserializes a JSON string into an {@link AboutInfo}.
     *
     * @param serializedAboutInfo the JSON string representing "About" information.
     * @return the {@link AboutInfo} object.
     * @throws JsonProcessingException if the JSON string cannot be parsed into an {@link AboutInfo}.
     */
    AboutInfo toAboutInfo(String serializedAboutInfo) throws JsonProcessingException;

    /**
     * Deserializes a JSON string into a {@link ResourceBundle}.
     *
     * @param serializedLanguageTagsSet the JSON string representing a resource bundle for localization.
     * @return the {@link ResourceBundle} object.
     * @throws JsonProcessingException if the JSON string cannot be parsed into a {@link ResourceBundle}.
     */
    ResourceBundle toResourceBundle(String serializedLanguageTagsSet) throws JsonProcessingException;
}
