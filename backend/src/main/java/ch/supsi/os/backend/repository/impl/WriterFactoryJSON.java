package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import ch.supsi.os.backend.service.domain.Writer;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Singleton;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementation of the {@link IWriterFactory} interface for managing writer strategies
 * using a JSON configuration file.
 * <p>
 * This class loads writer configurations from a {@code supportedwriters.json} file located in
 * the resources folder. It allows the creation of {@link WriterStrategy} instances and provides
 * information about available writers.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class WriterFactoryJSON implements IWriterFactory {

    /**
     * A map of writer keys to their corresponding {@link Writer} configurations.
     */
    private final Map<String, Writer> writerConfigs;

    /**
     * Constructs a {@link WriterFactoryJSON} and loads writer configurations from the JSON file.
     */
    public WriterFactoryJSON() {
        writerConfigs = new HashMap<>();
        try {
            loadWriters();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads writer configurations from the {@code supportedwriters.json} file.
     *
     * @throws RepositoryException if an error occurs during the loading process
     */
    private void loadWriters() throws RepositoryException {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream("/supportedwriters.json");
            if (is == null) {
                throw new RepositoryException("Writer configuration file not found: /supportedwriters.json");
            }

            Map<String, List<Writer>> root = mapper.readValue(is, new TypeReference<>() {});

            for (Writer config : root.get("writers")) {
                writerConfigs.put(config.getKey(), config);
            }
        } catch (Exception e) {
            throw new RepositoryException("Error loading writers", e);
        }
    }

    /**
     * Creates a {@link WriterStrategy} for the specified format.
     *
     * @param format the format for which to create the writer strategy (e.g., "pbm", "pgm", "ppm")
     * @return a {@link WriterStrategy} for the specified format
     * @throws RepositoryException if the format is not found or if an error occurs during instantiation
     */
    @Override
    public WriterStrategy create(String format) throws RepositoryException {
        Writer config = writerConfigs.get(format);
        if (config == null) {
            throw new RepositoryException("Unknown format: " + format);
        }

        try {
            Class<?> clazz = Class.forName(config.getClassPath());
            return (WriterStrategy) clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RepositoryException("Error creating writer: " + format, e);
        }
    }

    /**
     * Retrieves a list of all available writers.
     *
     * @return a {@link List} of {@link Writer} objects representing all available writers
     */
    @Override
    public List<Writer> getAvailableWriters() {
        return new ArrayList<>(writerConfigs.values());
    }
}
