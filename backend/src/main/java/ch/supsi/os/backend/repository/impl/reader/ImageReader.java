package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;

import java.io.File;

/**
 * Interface for reading image files.
 * <p>
 * Implementations of this interface provide methods to validate, read, and identify
 * the supported file extension of image files.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface ImageReader {

    /**
     * Reads an image from the specified file.
     *
     * @param file the file to read the image from
     * @return an {@link Image} object containing the image data
     * @throws RepositoryException if an error occurs during the reading process
     */
    Image read(File file) throws RepositoryException;

    /**
     * Validates whether the specified file is supported by this reader.
     *
     * @param file the file to validate
     * @return {@code true} if the file is supported, {@code false} otherwise
     */
    boolean validate(File file);

    /**
     * Retrieves the file extension supported by this reader.
     *
     * @return a {@link String} representing the supported file extension
     */
    String getExtension();
}
