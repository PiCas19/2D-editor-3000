package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.IReaderRepository;
import ch.supsi.os.backend.repository.impl.reader.ImageReader;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Singleton;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link IReaderRepository} interface for dynamically loading {@link ImageReader} instances
 * based on a JSON configuration file.
 *
 * <p>
 * The configuration file, {@code supportedreaders.json}, is expected to reside in the application's resources
 * folder. This class reads the file, parses it, and uses reflection to instantiate the specified classes.
 * </p>
 *
 * <h2>Usage</h2>
 * <p>
 * To use this class, ensure that the configuration file is correctly formatted and that all specified classes
 * implement the {@link ImageReader} interface.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class ReaderRepositoryJSON implements IReaderRepository {

    /**
     * The name of the configuration file containing the list of supported reader classes.
     */
    private static final String CONFIG_FILE = "supportedreaders.json";

    /**
     * Default constructor.
     */
    public ReaderRepositoryJSON() {}

    /**
     * Loads a list of {@link ImageReader} instances based on the configuration provided in the JSON file.
     *
     * <p>
     * This method reads the configuration file, parses the list of class names, and uses reflection to instantiate
     * each class. If any class is not found, cannot be instantiated, or does not implement the {@link ImageReader}
     * interface, it is skipped, and an error is logged to the standard error stream.
     * </p>
     *
     * @return a {@link List} of successfully instantiated {@link ImageReader} objects. If no valid readers are found,
     * the list will be empty.
     * @throws RuntimeException if the configuration file cannot be read or parsed.
     */
    @Override
    public List<ImageReader> loadReaders() {
        List<ImageReader> readerInstances = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (inputStream == null) {
                throw new FileNotFoundException("Configuration file not found: " + CONFIG_FILE);
            }

            JsonNode rootNode = objectMapper.readTree(inputStream);
            JsonNode readersNode = rootNode.get("readers");

            for (JsonNode readerClassName : readersNode) {
                String className = readerClassName.asText();
                try {
                    Class<?> clazz = Class.forName(className);
                    if (!ImageReader.class.isAssignableFrom(clazz)) {
                        throw new IllegalArgumentException("Class " + className + " does not implement ImageReader.");
                    }
                    ImageReader readerInstance = (ImageReader) clazz.getDeclaredConstructor().newInstance();
                    readerInstances.add(readerInstance);
                } catch (ClassNotFoundException e) {
                    System.err.println("Reader class not found: " + className);
                } catch (IllegalArgumentException e) {
                    System.err.println(e.getMessage());
                } catch (ReflectiveOperationException e) {
                    System.err.println("Failed to instantiate reader class: " + className);
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading configuration file: " + e.getMessage());
        }

        return readerInstances;
    }
}
