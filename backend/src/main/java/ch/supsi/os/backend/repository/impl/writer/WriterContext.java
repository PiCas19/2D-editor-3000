package ch.supsi.os.backend.repository.impl.writer;

import ch.supsi.os.backend.repository.api.IWriterFactory;
import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Context for managing and executing writing strategies for images.
 * <p>
 * This class utilizes the {@link IWriterFactory} to set the appropriate {@link WriterStrategy}
 * based on the specified format and executes the strategy to save an image.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class WriterContext {

    /**
     * The current writing strategy.
     */
    private WriterStrategy strategy;

    /**
     * The factory for creating writing strategies.
     */
    private final IWriterFactory factory;

    /**
     * Constructor for dependency injection.
     *
     * @param factory the {@link IWriterFactory} used to create writing strategies
     */
    @Inject
    public WriterContext(IWriterFactory factory) {
        this.factory = factory;
    }

    /**
     * Sets the writing strategy based on the specified format.
     *
     * @param format the format for which to set the writing strategy (e.g., "pbm", "pgm", "ppm")
     */
    public void setStrategy(String format) {
        try {
            this.strategy = factory.create(format);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Executes the currently set writing strategy to save the given image to the specified path.
     *
     * @param image the {@link Image} object to save
     * @param path  the path where the image will be saved
     * @throws ServiceException if no strategy is set or if an error occurs during execution
     */
    public void executeStrategy(Image image, String path) throws ServiceException {
        if (strategy == null) {
            throw new ServiceException("No strategy set");
        }
        try {
            strategy.execute(image, path);
        } catch (RepositoryException e) {
            throw new ServiceException(e.getMessage());
        }
    }
}
