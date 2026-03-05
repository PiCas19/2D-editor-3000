package ch.supsi.os.backend.repository.api;

import ch.supsi.os.backend.repository.impl.reader.ImageReader;

import java.util.List;

/**
 * Repository interface for managing image readers.
 * <p>
 * This interface defines a method to load all available {@link ImageReader} implementations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IReaderRepository {

    /**
     * Loads all available {@link ImageReader} instances.
     *
     * @return a {@link List} of {@link ImageReader} objects
     */
    List<ImageReader> loadReaders();
}
