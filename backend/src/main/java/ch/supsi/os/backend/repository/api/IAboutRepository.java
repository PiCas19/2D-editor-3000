package ch.supsi.os.backend.repository.api;

import ch.supsi.os.backend.service.domain.Developer;

import java.util.List;

/**
 * Repository interface for accessing "About" information of the application.
 * <p>
 * This interface defines methods to retrieve version details, build date, and
 * developer information for the application.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IAboutRepository {

    /**
     * Retrieves the version number of the application.
     *
     * @return a {@link String} representing the version number
     */
    String getNumberVersion();

    /**
     * Retrieves the build date of the application in the specified language.
     *
     * @param language the language code for the build date (e.g., "en", "it")
     * @return a {@link String} representing the build date in the specified language
     */
    String getBuildDate(String language);

    /**
     * Retrieves the list of developers of the application.
     *
     * @return a {@link List} of {@link Developer} objects representing the developers
     */
    List<Developer> getDevelopers();
}
