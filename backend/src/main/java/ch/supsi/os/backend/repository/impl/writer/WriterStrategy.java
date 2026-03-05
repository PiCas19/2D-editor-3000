package ch.supsi.os.backend.repository.impl.writer;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;

/**
 * Interface for writing image data to files using a specific strategy.
 * <p>
 * This interface defines methods for writing image data and includes default methods
 * for validating file paths and executing the write operation.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface WriterStrategy {

    /**
     * Executes the writing strategy after validating the specified file path.
     * <p>
     * This method first validates the file path and then writes the image data to the file.
     * </p>
     *
     * @param image the {@link Image} object to write
     * @param path  the path where the image will be saved
     * @throws RepositoryException if the file path is invalid or if an error occurs during writing
     */
    default void execute(Image image, String path) throws RepositoryException {
        validate(path);
        write(image, path);
    }

    /**
     * Validates the specified file path.
     * <p>
     * Checks the following:
     * <ul>
     *     <li>The file exists and is writable (if it exists).</li>
     *     <li>The file name does not contain invalid characters.</li>
     *     <li>The path does not point to a directory.</li>
     *     <li>The parent directory exists and is writable.</li>
     * </ul>
     *
     * @param path the file path to validate
     * @throws RepositoryException if the file path is invalid
     */
    default void validate(String path) throws RepositoryException {
        java.io.File file = new java.io.File(path);
        if (file.exists() && !file.canWrite()) {
            throw new RepositoryException("The specified file exists but is not writable.");
        }
        if (!file.getName().matches("^[^<>:\"/\\\\|?*]+$")) {
            throw new RepositoryException("The specified path contains invalid characters.");
        }
        if (file.isDirectory()) {
            throw new RepositoryException("The specified path is a directory, not a file.");
        }
        java.io.File parentDir = file.getParentFile();
        if (parentDir != null && (!parentDir.exists() || !parentDir.canWrite())) {
            throw new RepositoryException("The directory is either non-existent or not writable.");
        }
    }

    /**
     * Writes the given image data to the specified file path.
     *
     * @param image the {@link Image} object to write
     * @param path  the path where the image will be saved
     * @throws RepositoryException if an error occurs during the writing process
     */
    void write(Image image, String path) throws RepositoryException;
}
