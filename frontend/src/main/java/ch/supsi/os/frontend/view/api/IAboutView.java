package ch.supsi.os.frontend.view.api;

import ch.supsi.os.frontend.model.impl.domain.AboutInfo;

/**
 * Interface for the "About" view component.
 *
 * <p>This interface defines a method to display information about the application, encapsulated in an {@link AboutInfo} object.
 * Implementations of this interface are responsible for presenting this information to the user.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IAboutView {

    /**
     * Displays the "About" information.
     *
     * @param aboutInfo an {@link AboutInfo} object containing details about the application, such as version, author, and description.
     */
    void showAbout(AboutInfo aboutInfo);
}
