package ch.supsi.os.backend.repository.impl.reader;

import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.Pixel;

import java.io.*;

/**
 * Reader for PPM (Portable Pixmap) files in ASCII format.
 * <p>
 * This class implements the {@link ImageReader} interface to validate and read PPM files
 * and parse their contents into an {@link Image} object.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class PPMReader implements ImageReader {

    /**
     * Validates if the given file is a valid PPM file in ASCII format.
     *
     * @param file the file to validate
     * @return {@code true} if the file is a valid PPM file, {@code false} otherwise
     */
    @Override
    public boolean validate(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String magicNumber = br.readLine();
            if (!"P3".equals(magicNumber)) {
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
                int maxRGBValue = Integer.parseInt(line);
                if (maxRGBValue <= 0 || maxRGBValue > 255) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }

            return true;
        } catch (IOException e) {
            System.out.println("Something went wrong while validating PPM file: " + file.getName());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Returns the supported file extension for this reader.
     *
     * @return the string "ppm"
     */
    @Override
    public String getExtension() {
        return "ppm";
    }

    /**
     * Reads a PPM file in ASCII format and returns an {@link Image} object.
     *
     * @param file the file to read
     * @return the {@link Image} object containing the image data
     */
    @Override
    public Image read(File file) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
            String format = br.readLine();
            if (!format.equals("P3")) {
                throw new IOException("Invalid PPM format. Expected P3.");
            }

            String line;
            while ((line = br.readLine()).startsWith("#")) {
            }
            String[] dimensions = line.split(" ");
            int width = Integer.parseInt(dimensions[0]);
            int height = Integer.parseInt(dimensions[1]);

            br.readLine();

            return readPPMASCII(br, width, height);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Reads the pixel data from a PPM file in ASCII format and creates an {@link Image}.
     *
     * @param br     the {@link BufferedReader} for reading the file
     * @param width  the width of the image
     * @param height the height of the image
     * @return the {@link Image} object containing the pixel data
     * @throws IOException if an error occurs while reading the pixel data
     */
    private static Image readPPMASCII(BufferedReader br, int width, int height) throws IOException {
        Image image = new Image(width, height);
        String[] colorValues = new String[0];
        int valueIndex = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int r = 0, g = 0, b = 0;
                for (int i = 0; i < 3; i++) {
                    if (valueIndex >= colorValues.length) {
                        String line = br.readLine();
                        if (line == null) {
                            throw new IOException("Unexpected end of file");
                        }
                        colorValues = line.trim().split("\\s+");
                        valueIndex = 0;
                    }
                    int colorComponent = Integer.parseInt(colorValues[valueIndex]);
                    valueIndex++;
                    colorComponent = Math.min(255, Math.max(0, colorComponent));

                    if (i == 0) r = colorComponent;
                    else if (i == 1) g = colorComponent;
                    else b = colorComponent;
                }
                image.setPixel(x, y, new Pixel(r, g, b));
            }
        }
        return image;
    }
}
