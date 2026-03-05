package ch.supsi.os.frontend.model.impl.domain;

import java.util.Collections;
import java.util.List;

/**
 * Represents the about information of the application.
 *
 * <p>This includes the application version, build date, and a list of developers.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class AboutInfo {
    private final String version;
    private final String buildDate;
    private final List<Developer> developers;

    /**
     * Constructs an {@code AboutInfo} object with the specified version, build date, and developers.
     *
     * @param version    the application version.
     * @param buildDate  the build date of the application.
     * @param developers the list of developers who contributed to the application.
     */
    public AboutInfo(String version, String buildDate, List<Developer> developers) {
        this.version = version;
        this.buildDate = buildDate;
        this.developers = Collections.unmodifiableList(developers);
    }

    /**
     * Gets the application version.
     *
     * @return the version of the application.
     */
    public String getVersion() {
        return version;
    }

    /**
     * Gets the build date of the application.
     *
     * @return the build date.
     */
    public String getBuildDate() {
        return buildDate;
    }

    /**
     * Gets the list of developers who contributed to the application.
     *
     * @return an unmodifiable list of developers.
     */
    public List<Developer> getDevelopers() {
        return developers;
    }
}
