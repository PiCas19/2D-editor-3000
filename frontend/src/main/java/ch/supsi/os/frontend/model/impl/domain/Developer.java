package ch.supsi.os.frontend.model.impl.domain;

/**
 * Represents a developer of the application.
 *
 * <p>Contains the developer's name, email, and role within the project.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class Developer {
    private final String name;
    private final String email;
    private final String role;

    /**
     * Constructs a {@code Developer} object with the specified name, email, and role.
     *
     * @param name  the name of the developer.
     * @param email the email address of the developer.
     * @param role  the role of the developer in the project.
     */
    public Developer(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    /**
     * Gets the name of the developer.
     *
     * @return the developer's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the email address of the developer.
     *
     * @return the developer's email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the role of the developer in the project.
     *
     * @return the developer's role.
     */
    public String getRole() {
        return role;
    }
}
