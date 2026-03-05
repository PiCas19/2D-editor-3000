package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.repository.exception.RepositoryException;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * Reader for PBM (Portable Bitmap) files in ASCII format.
 * <p>
 * This class implements the {@link ImageReader} interface to validate and read PBM files
 * and parse their contents into an {@link Image} object.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class PBMReader implements ImageReader {

    /**
     * Validates if the given file is a valid PBM file in ASCII format.
     *
     * @param file the file to validate
     * @return {@code true} if the file is a valid PBM file, {@code false} otherwise
     */
    @Override
    public boolean validate(File file){
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String magicNumber = br.readLine();
            if (!"P1".equals(magicNumber)) {
                return false;
            }

            String line;
            do {
                line = br.readLine().trim();
            } while (line.startsWith("#"));

            String[] sizes = line.split(" ");
            if (sizes.length != 2) {
                return false;
            }

            try {
                int width = Integer.parseInt(sizes[0]);
                int height = Integer.parseInt(sizes[1]);
                if (width <= 0 || height <= 0) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Returns the supported file extension for this reader.
     *
     * @return the string "pbm"
     */
    @Override
    public String getExtension() {
        return "pbm";
    }

    /**
     * Reads a PBM file in ASCII format and returns an {@link Image} object.
     *
     * @param file the file to read
     * @return the {@link Image} object containing the image data
     * @throws RepositoryException if an error occurs during the reading process
     */
    @Override
    public Image read(File file) throws RepositoryException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String magicNumber = br.readLine();
            if (!"P1".equals(magicNumber)) {
                throw new IllegalArgumentException("Invalid format, expected P1 but found: " + magicNumber);
            }

            String line;
            do {
                line = br.readLine().trim();
            } while (line.startsWith("#"));

            String[] sizes = line.split(" ");
            int width = Integer.parseInt(sizes[0]);
            int height = Integer.parseInt(sizes[1]);

            return readPBMASCII(br, width, height);
        } catch (IOException e) {
            String t = "Something went wrong while reading file " + file.getName() + " : " + e.getMessage();
            throw new RepositoryException(t);
        }
    }

    /**
     * Reads the pixel data from a PBM file in ASCII format and creates an {@link Image}.
     *
     * @param br     the {@link BufferedReader} for reading the file
     * @param width  the width of the image
     * @param height the height of the image
     * @return the {@link Image} object containing the pixel data
     * @throws IOException if an error occurs while reading the pixel data
     */
    private Image readPBMASCII(BufferedReader br, int width, int height) throws IOException {
        Image image = new Image(width, height);

        for (int y = 0; y < height; y++) {
            String line = br.readLine();
            if (line == null) {
                throw new IOException("Unexpected end of file");
            }
            String[] pixelValues = line.trim().split("\\s+");
            for (int x = 0; x < width; x++) {
                if (x >= pixelValues.length) {
                    throw new IOException("Not enough pixel values for width " + width);
                }
                boolean isBlack = pixelValues[x].equals("1");
                Pixel pixel = isBlack ? Pixel.blackPixel() : Pixel.whitePixel();
                image.setPixel(x, y, pixel);
            }
        }
        return image;
    }
}
