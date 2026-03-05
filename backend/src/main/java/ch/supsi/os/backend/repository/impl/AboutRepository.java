package ch.supsi.os.backend.repository.impl;

import ch.supsi.os.backend.repository.api.IAboutRepository;
import ch.supsi.os.backend.service.domain.Developer;
import com.google.inject.Singleton;

import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Implementation of the {@link IAboutRepository} interface for retrieving "About" information.
 * <p>
 * This class loads properties from the {@code about.properties} file, such as the version,
 * build date, and developer information.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class AboutRepository implements IAboutRepository {

    private static final String ABOUT_PROPERTIES_PATH = "/about.properties";

    /**
     * Properties object holding data loaded from the {@code about.properties} file.
     */
    private final Properties aboutProperties;

    /**
     * Constructs an instance of {@link AboutRepository} and loads the {@code about.properties} file.
     */
    public AboutRepository() {
        aboutProperties = loadPomProperties();
    }

    /**
     * Loads the {@code about.properties} file into a {@link Properties} object.
     *
     * @return a {@link Properties} object containing data from the {@code about.properties} file
     */
    private Properties loadPomProperties() {
        Properties pomProperties = new Properties();
        try (InputStream pomStream = this.getClass().getResourceAsStream(ABOUT_PROPERTIES_PATH)) {
            if (pomStream != null) {
                pomProperties.load(pomStream);
            }
        } catch (IOException ignored) {
            // Handle silently if the file is not found or can't be loaded
        }
        return pomProperties;
    }

    /**
     * Formats a date string into a localized format.
     *
     * @param dateString the date string in the format "yyyy/MM/dd HH:mm:ss Z"
     * @param language   the language tag (e.g., "en", "it") for localization
     * @return a formatted date string in the localized format
     */
    private String formatDateString(String dateString, String language) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return "";
        }
        Locale locale = Locale.forLanguageTag(language);
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss Z");
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMMM yyyy HH:mm:ss", locale);
        Date date = new Date();
        try {
            date = inputFormat.parse(dateString);
        } catch (ParseException e) {
            // Handle silently if the date can't be parsed
        }
        return outputFormat.format(date);
    }

    /**
     * Retrieves the application version number from the properties file.
     *
     * @return a {@link String} representing the version number
     */
    @Override
    public String getNumberVersion() {
        return aboutProperties.getProperty("version");
    }

    /**
     * Retrieves the build date of the application in a localized format.
     *
     * @param language the language tag (e.g., "en", "it") for localization
     * @return a localized date string representing the build date
     */
    @Override
    public String getBuildDate(String language) {
        return formatDateString(aboutProperties.getProperty("build.date"), language);
    }

    /**
     * Retrieves a list of developers from the properties file.
     *
     * @return a {@link List} of {@link Developer} objects representing the developers
     */
    @Override
    public List<Developer> getDevelopers() {
        List<Developer> developers = new ArrayList<>();
        for (int i = 1; ; i++) {
            String prefix = "developer." + i;
            String name = aboutProperties.getProperty(prefix + ".name");
            String email = aboutProperties.getProperty(prefix + ".email");
            String role = aboutProperties.getProperty(prefix + ".role");

            if (name == null || email == null || role == null) {
                break;
            }
            Developer developer = new Developer(name, email, role);
            developers.add(developer);
        }
        return developers;
    }
}
