package ch.supsi.os.backend.repository.impl.writer;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Writer strategy for saving images in PPM (Portable Pixmap) ASCII format.
 * <p>
 * This class implements the {@link WriterStrategy} interface to save an {@link Image} object
 * as a PPM file, preserving the color information for each pixel.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class PPMWriter implements WriterStrategy {

    /**
     * Writes the given {@link Image} to the specified file path in PPM ASCII format.
     *
     * @param image the {@link Image} object to write
     * @param path  the path where the PPM file will be saved
     * @throws RepositoryException if an error occurs while saving the file
     */
    @Override
    public void write(Image image, String path) throws RepositoryException {
        try {
            try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
                // Write PPM header
                writer.println("P3");
                writer.println(image.getWidth() + " " + image.getHeight());
                writer.println("255");

                // Write pixel data
                Pixel[][] pixels = image.getPixelsCopy();
                for (int y = 0; y < image.getHeight(); y++) {
                    for (int x = 0; x < image.getWidth(); x++) {
                        Pixel pixel = pixels[y][x];
                        // Write RGB values for each pixel
                        writer.printf("%d %d %d ",
                                pixel.getRed(),
                                pixel.getGreen(),
                                pixel.getBlue()
                        );
                    }
                    writer.println();
                }
            }
        } catch (IOException e) {
            throw new RepositoryException("Failed to save the file, caused by: " + e.getMessage());
        }
    }
}
