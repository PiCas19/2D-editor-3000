package ch.supsi.os.backend.service.api;

import ch.supsi.os.backend.service.domain.AboutInfo;

/**
 * Service interface for retrieving "About" information.
 * <p>
 * This interface defines a method for accessing general information about the application,
 * such as version, build date, and developers.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IAboutService {

    /**
     * Retrieves general "About" information about the application.
     *
     * @return an {@link AboutInfo} object containing details about the application
     */
    AboutInfo getAboutInfo();
}
