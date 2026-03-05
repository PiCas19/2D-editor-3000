package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.repository.api.IReaderRepository;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.io.File;
import java.util.List;

/**
 * The {@code ChainHandler} class is responsible for handling the chain of responsibility pattern
 * for reading image files. It attempts to process a given file using a list of available {@link ImageReader}
 * implementations until a compatible reader is found.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Load a list of available image readers from the repository.</li>
 *   <li>Validate and read the file using the first compatible reader in the chain.</li>
 *   <li>Throw an exception if no compatible reader is found.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring a single instance is used throughout the application.</p>
 *
 * @see IReaderRepository
 * @see ImageReader
 * @see RepositoryException
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class ChainHandler {

    private final IReaderRepository readerRepository;

    /**
     * Constructs a {@code ChainHandler} instance with the required dependencies.
     *
     * @param readerRepository the {@link IReaderRepository} that provides the list of available readers
     */
    @Inject
    public ChainHandler(IReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }

    /**
     * Reads an image file using the chain of responsibility pattern. The method iterates through a list
     * of available readers and uses the first compatible reader to process the file.
     *
     * @param filePath the path to the image file to be read
     * @return the {@link Image} object representing the read image
     * @throws RepositoryException if no compatible readers are found
     */
    public Image read(String filePath) throws RepositoryException {
        File file = new File(filePath);
        List<ImageReader> readers = readerRepository.loadReaders();

        for (ImageReader reader : readers) {
            if (reader.validate(file)) {
                Image image = reader.read(file);
                image.setDefaultPath(filePath);
                image.setDefaultExtension(reader.getExtension());
                return image;
            }
        }
        throw new RepositoryException("No compatible readers found");
    }
}
