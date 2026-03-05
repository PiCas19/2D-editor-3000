package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

import java.io.*;

/**
 * Reader for PGM (Portable Graymap) files in ASCII format.
 * <p>
 * This class implements the {@link ImageReader} interface to validate and read PGM files
 * and parse their contents into an {@link Image} object.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class PGMReader implements ImageReader {

    /**
     * Validates if the given file is a valid PGM file in ASCII format.
     *
     * @param file the file to validate
     * @return {@code true} if the file is a valid PGM file, {@code false} otherwise
     */
    @Override
    public boolean validate(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String magicNumber = br.readLine();
            if (!"P2".equals(magicNumber)) {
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

                line = br.readLine().trim();
                int maxGrayValue = Integer.parseInt(line);
                if (maxGrayValue <= 0 || maxGrayValue > 255) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }

            return true;

        } catch (IOException e) {
            System.out.println("Something went wrong while validating PGM file: " + file.getName());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Returns the supported file extension for this reader.
     *
     * @return the string "pgm"
     */
    @Override
    public String getExtension() {
        return "pgm";
    }

    /**
     * Reads a PGM file in ASCII format and returns an {@link Image} object.
     *
     * @param file the file to read
     * @return the {@link Image} object containing the image data
     */
    @Override
    public Image read(File file) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
            String format = br.readLine();
            if (!format.equals("P2")) {
                throw new IOException("Invalid format. Expected P2, but found: " + format);
            }

            String line;
            while ((line = br.readLine()).startsWith("#")) {}
            String[] dimensions = line.split(" ");
            int width = Integer.parseInt(dimensions[0]);
            int height = Integer.parseInt(dimensions[1]);
            int maxGrayValue = Integer.parseInt(br.readLine().trim());

            return readPGMASCII(br, width, height, maxGrayValue);
        } catch (IOException e) {
            System.out.println("Something went wrong while reading PGM file: " + file.getName());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Reads the pixel data from a PGM file in ASCII format and creates an {@link Image}.
     *
     * @param br           the {@link BufferedReader} for reading the file
     * @param width        the width of the image
     * @param height       the height of the image
     * @param maxGrayValue the maximum gray value in the PGM file
     * @return the {@link Image} object containing the pixel data
     * @throws IOException if an error occurs while reading the pixel data
     */
    private static Image readPGMASCII(BufferedReader br, int width, int height, int maxGrayValue) throws IOException {
        Image image = new Image(width, height);
        String[] grayValues = new String[0];
        int valueIndex = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (valueIndex >= grayValues.length) {
                    String line = br.readLine();
                    if (line == null) {
                        throw new IOException("Unexpected end of file");
                    }
                    grayValues = line.trim().split("\\s+");
                    valueIndex = 0;
                }
                if (valueIndex >= grayValues.length) {
                    throw new IOException("Not enough gray values for width " + width);
                }
                int gray = Integer.parseInt(grayValues[valueIndex]);
                valueIndex++;
                gray = Math.min(255, Math.max(0, (gray * 255) / maxGrayValue));
                image.setPixel(x, y, new Pixel(gray, gray, gray));
            }
        }
        return image;
    }
}
