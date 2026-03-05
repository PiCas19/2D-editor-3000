package ch.supsi.os.backend.repository.api;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.repository.impl.writer.WriterStrategy;
import ch.supsi.os.backend.service.domain.Writer;

import java.util.List;

/**
 * Repository interface for managing image writers.
 * <p>
 * This interface defines methods for creating writer strategies and retrieving
 * metadata about available writers.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IWriterFactory {

    /**
     * Creates a {@link WriterStrategy} for the specified image format.
     *
     * @param format the format for which to create the writer strategy (e.g., "png", "jpg")
     * @return a {@link WriterStrategy} object for the specified format
     * @throws RepositoryException if no writer strategy is available for the specified format
     */
    WriterStrategy create(String format) throws RepositoryException;

    /**
     * Retrieves a list of all available writers.
     *
     * @return a {@link List} of {@link Writer} objects representing available writers
     */
    List<Writer> getAvailableWriters();
}
