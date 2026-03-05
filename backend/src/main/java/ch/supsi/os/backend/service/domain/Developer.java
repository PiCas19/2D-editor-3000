package ch.supsi.os.backend.service.domain;

/**
 * Represents a developer associated with the application.
 * <p>
 * This class contains information about a developer, including their name, email, and role.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Developer {

    /**
     * The name of the developer.
     */
    private String name;

    /**
     * The email address of the developer.
     */
    private String email;

    /**
     * The role of the developer within the application team.
     */
    private String role;

    /**
     * Constructs a {@link Developer} object with the specified name, email, and role.
     *
     * @param name  the name of the developer
     * @param email the email address of the developer
     * @param role  the role of the developer
     */
    public Developer(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    /**
     * Retrieves the name of the developer.
     *
     * @return the name of the developer
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the email address of the developer.
     *
     * @return the email address of the developer
     */
    public String getEmail() {
        return email;
    }

    /**
     * Retrieves the role of the developer.
     *
     * @return the role of the developer
     */
    public String getRole() {
        return role;
    }
}
