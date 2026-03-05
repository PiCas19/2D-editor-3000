package ch.supsi.os.backend.service.domain;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;

import java.util.Collections;
import java.util.List;

/**
 * Represents general "About" information about the application, such as version, build date, and developers.
 * <p>
 * This class is immutable and implements the {@link Visitable} interface, allowing it to be processed
 * or serialized using an {@link ISerializerVisitor}.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class AboutInfo implements Visitable {

    /**
     * The version of the application.
     */
    private final String version;

    /**
     * The build date of the application.
     */
    private final String buildDate;

    /**
     * The list of developers associated with the application.
     */
    private final List<Developer> developers;

    /**
     * Constructs an {@link AboutInfo} object with the specified version, build date, and list of developers.
     *
     * @param version    the version of the application
     * @param buildDate  the build date of the application
     * @param developers the list of {@link Developer} objects representing the developers
     */
    public AboutInfo(String version, String buildDate, List<Developer> developers) {
        this.version = version;
        this.buildDate = buildDate;
        this.developers = Collections.unmodifiableList(developers);
    }

    /**
     * Retrieves the version of the application.
     *
     * @return the version of the application
     */
    public String getVersion() {
        return version;
    }

    /**
     * Retrieves the build date of the application.
     *
     * @return the build date of the application
     */
    public String getBuildDate() {
        return buildDate;
    }

    /**
     * Retrieves the list of developers associated with the application.
     *
     * @return an unmodifiable list of {@link Developer} objects
     */
    public List<Developer> getDevelopers() {
        return developers;
    }

    /**
     * Accepts an {@link ISerializerVisitor} to process or serialize the {@link AboutInfo}.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     */
    @Override
    public String accept(ISerializerVisitor visitor) {
        return visitor.visit(this);
    }
}
