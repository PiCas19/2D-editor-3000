package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import ch.supsi.os.backend.service.impl.transformation.TransformationStrategy;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.google.inject.Singleton;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementation of the {@link ITransformationFactory} interface for managing transformations
 * using a JSON configuration file.
 * <p>
 * This class loads a list of transformations from a {@code transformations.json} file located in
 * the resources folder, allowing for the creation and retrieval of transformation strategies.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class TransformationFactoryJSON implements ITransformationFactory {

    /**
     * A map of transformation translation keys to their corresponding {@link Transformation} objects.
     */
    private final Map<String, Transformation> transformations;

    /**
     * Constructs a {@link TransformationFactoryJSON} and loads transformations from the JSON file.
     */
    public TransformationFactoryJSON() {
        transformations = new HashMap<>();
        loadTransformations();
    }

    /**
     * Loads the list of transformations from the {@code transformations.json} file.
     * <p>
     * The transformations are stored in the {@link #transformations} map, indexed by their translation keys.
     * </p>
     */
    @Override
    public void loadTransformations() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            SimpleModule module = new SimpleModule();
            mapper.registerModule(module);

            InputStream is = getClass().getResourceAsStream("/transformations.json");
            if (is == null) {
                throw new RuntimeException("Transformations JSON file not found");
            }

            Map<String, List<Transformation>> root = mapper.readValue(is, new TypeReference<>() {});
            for (Transformation transformation : root.get("transformations")) {
                transformations.put(transformation.getTranslationKey(), transformation);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error loading transformations", e);
        }
    }

    /**
     * Creates a {@link TransformationStrategy} for the specified transformation name.
     *
     * @param name the name of the transformation
     * @return a {@link TransformationStrategy} for the specified transformation
     * @throws RepositoryException if the transformation is not found or if an error occurs during instantiation
     */
    @Override
    public Transformation createStrategy(String name) throws RepositoryException {
        Transformation transformation = transformations.get(name);
        if (transformation == null) {
            throw new RepositoryException("Unknown transformation: " + name);
        }
        return transformation;
    }

    /**
     * Retrieves a list of all available transformations.
     *
     * @return a {@link List} of {@link Transformation} objects representing all available transformations
     */
    @Override
    public List<Transformation> getAvailableTransformations() {
        return new ArrayList<>(transformations.values());
    }

    /**
     * Retrieves a specific transformation by its name.
     *
     * @param name the name of the transformation
     * @return the {@link Transformation} object corresponding to the specified name
     */
    @Override
    public Transformation get(String name) {
        return transformations.get(name);
    }
}
