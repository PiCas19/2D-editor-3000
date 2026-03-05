package ch.supsi.os.frontend.model.api;

import ch.supsi.os.frontend.model.impl.domain.AboutInfo;

/**
 * Interface for the About Model.
 * Provides methods to retrieve information about the application.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public interface IAboutModel {

    /**
     * Retrieves information about the application, such as its name, version, and authors.
     *
     * @return an {@code AboutInfo} object containing the application's details
     */
    AboutInfo getAboutInfo();
}
