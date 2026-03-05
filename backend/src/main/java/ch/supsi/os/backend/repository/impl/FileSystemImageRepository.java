package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.IImageRepository;
import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.repository.impl.reader.ChainHandler;
import ch.supsi.os.backend.repository.impl.writer.WriterContext;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Writer;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

/**
 * Implementation of the {@link IImageRepository} interface for managing image files
 * in the file system.
 * <p>
 * This class uses a {@link ChainHandler} for reading images, a {@link WriterContext} for
 * writing images, and an {@link IWriterFactory} for managing available writers.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class FileSystemImageRepository implements IImageRepository {

    /**
     * Handler for reading images using a chain of readers.
     */
    private final ChainHandler chainHandler;

    /**
     * Context for managing writing strategies.
     */
    private final WriterContext context;

    /**
     * Factory for retrieving available writers.
     */
    private final IWriterFactory factory;

    /**
     * Constructor for dependency injection.
     *
     * @param chainHandler the {@link ChainHandler} for reading images
     * @param context      the {@link WriterContext} for managing writing strategies
     * @param factory      the {@link IWriterFactory} for retrieving available writers
     */
    @Inject
    public FileSystemImageRepository(ChainHandler chainHandler, WriterContext context, IWriterFactory factory) {
        this.chainHandler = chainHandler;
        this.context = context;
        this.factory = factory;
    }

    /**
     * Loads an image from the specified file path.
     *
     * @param path the path of the image file to load
     * @return an {@link Image} object representing the loaded image
     * @throws RepositoryException if an error occurs during the loading process
     */
    @Override
    public Image load(String path) throws RepositoryException {
        return chainHandler.read(path);
    }

    /**
     * Saves the given image to the specified file path in the specified format.
     *
     * @param image  the {@link Image} object to save
     * @param format the format in which to save the image (e.g., "pbm", "pgm", "ppm")
     * @param path   the path where the image will be saved
     * @throws RepositoryException if an error occurs during the saving process
     */
    @Override
    public void save(Image image, String format, String path) throws RepositoryException {
        context.setStrategy(format);
        try {
            context.executeStrategy(image, path);
        } catch (ServiceException e) {
            throw new RepositoryException(e.getMessage());
        }
    }

    /**
     * Retrieves a list of available writers for saving images.
     *
     * @return a {@link List} of {@link Writer} objects representing available writers
     */
    @Override
    public List<Writer> getAvailableWriters() {
        return factory.getAvailableWriters();
    }
}
